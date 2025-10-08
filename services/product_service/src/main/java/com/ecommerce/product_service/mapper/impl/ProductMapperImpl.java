package com.ecommerce.product_service.mapper.impl;

import com.ecommerce.product_service.dto.request.ProductRequestDTO;
import com.ecommerce.product_service.dto.response.ProductResponseDTO;
import com.ecommerce.product_service.entity.Product;
import com.ecommerce.product_service.exception.ResourceNotFoundException;
import com.ecommerce.product_service.mapper.api.ProductMapper;
import com.ecommerce.product_service.repo.ProductRepository;
import com.ecommerce.product_service.util.Status;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.Optional;
import java.util.UUID;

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
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        product.setCreatedAt(timestamp);
        product.setUpdatedAt(timestamp);

        if (product.getStatus() == null) {
            product.setStatus(Status.PENDING);
        }
        return product;
    }


    public Product dtoToEntityUpdate(ProductRequestDTO productRequestDTO){
        Optional<Product> existingProductOpt = productRepository.findById(productRequestDTO.getProductId());

        if (existingProductOpt.isPresent()) {
            Product existingProduct = existingProductOpt.get();
            modelMapper.getConfiguration().setSkipNullEnabled(true);
            modelMapper.map(productRequestDTO, existingProduct);
            existingProduct.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

            return existingProduct;
        }else {
            throw new ResourceNotFoundException("Product not found with id");
        }

    }

    public Product dtoToEntityUpdateWithId(UUID productId, Status status, UUID stewardId, String stewardReason){
        Optional<Product> existingProductOpt = productRepository.findById(productId);

        if (existingProductOpt.isPresent()) {
            Product existingProduct = existingProductOpt.get();
            existingProduct.setStatus(status);
            existingProduct.setStewardId(stewardId);
            existingProduct.setStewardReason(stewardReason);
            existingProduct.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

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
