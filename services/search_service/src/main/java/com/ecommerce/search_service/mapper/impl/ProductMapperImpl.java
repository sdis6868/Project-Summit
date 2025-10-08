package com.ecommerce.search_service.mapper.impl;

import com.ecommerce.search_service.dto.request.ProductRequestDTO;
import com.ecommerce.search_service.dto.response.ProductResponseDTO;
import com.ecommerce.search_service.entity.Product;
import com.ecommerce.search_service.exception.ResourceNotFoundException;
import com.ecommerce.search_service.mapper.api.ProductMapper;
import com.ecommerce.search_service.repo.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Optional;

@Component
@Qualifier("ProductMapperImpl")
public class ProductMapperImpl implements ProductMapper {

    private final ModelMapper modelMapper;
    private final ProductRepository productRepository;

    public ProductMapperImpl(ModelMapper modelMapper, ProductRepository productRepository) {
        this.modelMapper = modelMapper;
        this.productRepository = productRepository;
    }

    public Product dtoToEntity(ProductRequestDTO productRequestDTO) {
        Product product = modelMapper.map(productRequestDTO, Product.class);
        Date timestamp = new Date(System.currentTimeMillis());
        product.setCreatedAt(timestamp);
        product.setUpdatedAt(timestamp);

        return product;
    }


    public Product dtoToEntityUpdate(ProductRequestDTO productRequestDTO){
        Optional<Product> existingProductOpt = productRepository.findById(productRequestDTO.getProductId());

        if (existingProductOpt.isPresent()) {
            Product existingProduct = existingProductOpt.get();
            modelMapper.getConfiguration().setSkipNullEnabled(true);
            modelMapper.map(productRequestDTO, existingProduct);
            existingProduct.setUpdatedAt(new Date(System.currentTimeMillis()));

            return existingProduct;
        }else {
            throw new ResourceNotFoundException("Product not found with id");
        }

    }



    public ProductRequestDTO entityToDto(Product product){
        return modelMapper.map(product, ProductRequestDTO.class);
    }
    public ProductResponseDTO entityToResponseDto(Product product){
        return modelMapper.map(product, ProductResponseDTO.class);
    }

}
