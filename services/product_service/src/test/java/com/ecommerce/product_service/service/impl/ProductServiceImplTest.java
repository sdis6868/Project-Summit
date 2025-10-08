package com.ecommerce.product_service.service.impl;

import com.ecommerce.product_service.dto.request.ProductRequestDTO;
import com.ecommerce.product_service.dto.response.ProductResponseDTO;
import com.ecommerce.product_service.entity.Product;
import com.ecommerce.product_service.mapper.api.ProductMapper;
import com.ecommerce.product_service.repo.ProductRepository;
import com.ecommerce.product_service.util.ProductResponseHelper;
import com.ecommerce.product_service.util.Status;
import com.ecommerce.product_service.validator.api.ProductValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductValidator productValidator;

    @Mock
    private ProductResponseHelper productResponseHelper;

    @Mock
    private S3Service s3Service;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;
    private ProductRequestDTO productRequestDTO;
    private ProductResponseDTO productResponseDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        product = new Product();
        product.setProductId(UUID.randomUUID());
        product.setProductName("Test Product");

        productRequestDTO = new ProductRequestDTO();
        productRequestDTO.setProductName("Test Product");

        productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setProductId(product.getProductId());
    }

    @Test
    void testCreateProduct() {
        when(productMapper.dtoToEntity(productRequestDTO)).thenReturn(product);
        when(productRepository.save(product)).thenReturn(product);
        when(productResponseHelper.toProductResponseWithPresignedUrl(product, true))
                .thenReturn(productResponseDTO);

        ProductResponseDTO response = productService.create(productRequestDTO);

        assertEquals(product.getProductId(), response.getProductId());
        verify(productValidator).postValidator(productRequestDTO);
        verify(productRepository).save(product);
    }

    @Test
    void testUpdateProduct() {
        when(productMapper.dtoToEntityUpdate(productRequestDTO)).thenReturn(product);
        when(productRepository.save(product)).thenReturn(product);
        when(productResponseHelper.toProductResponseWithPresignedUrl(product, true))
                .thenReturn(productResponseDTO);

        ProductResponseDTO response = productService.update(productRequestDTO);

        assertEquals(product.getProductId(), response.getProductId());
        verify(productValidator).patchValidator(productRequestDTO);
        verify(productRepository).save(product);
    }

    @Test
    void testDeleteProduct() {
        UUID productId = product.getProductId();
        when(productRepository.findById(productId)).thenReturn(Optional.of(product));

        productService.delete(productId);

        verify(productValidator).deleteValidator(productId);
        verify(productRepository).delete(product);
    }

    @Test
    void testFindById() {
        UUID productId = product.getProductId();
        when(productRepository.findById(productId)).thenReturn(Optional.of(product));
        when(productResponseHelper.toProductResponseWithPresignedUrl(product, false))
                .thenReturn(productResponseDTO);

        ProductResponseDTO response = productService.findById(productId);

        assertEquals(product.getProductId(), response.getProductId());
        verify(productValidator).getValidator(productId);
    }

    @Test
    void testFindAll() {
        Page<Product> page = new PageImpl<>(List.of(product));
        when(productRepository.findAll(PageRequest.of(0, 10))).thenReturn(page);
        when(productResponseHelper.toProductResponseWithPresignedUrl(product, false))
                .thenReturn(productResponseDTO);

        Page<ProductResponseDTO> responsePage = productService.findAll(0, 10);

        assertEquals(1, responsePage.getContent().size());
        assertEquals(product.getProductId(), responsePage.getContent().get(0).getProductId());
    }

    @Test
    void testGetAllByCategory() {
        UUID categoryId = UUID.randomUUID();
        Page<Product> page = new PageImpl<>(List.of(product));
        when(productRepository.findByCategory_CategoryIdAndStatus(categoryId, Status.ACCEPTED, PageRequest.of(0, 10)))
                .thenReturn(page);
        when(productResponseHelper.toProductResponseWithPresignedUrl(product, false))
                .thenReturn(productResponseDTO);

        Page<ProductResponseDTO> responsePage = productService.getAllByCategory(categoryId, 0, 10);

        assertEquals(1, responsePage.getContent().size());
        assertEquals(product.getProductId(), responsePage.getContent().get(0).getProductId());
    }

    @Test
    void testGetAllByStatus() {
        Page<Product> page = new PageImpl<>(List.of(product));
        when(productRepository.findByStatus(Status.ACCEPTED, PageRequest.of(0, 10))).thenReturn(page);
        when(productResponseHelper.toProductResponseWithPresignedUrl(product, false))
                .thenReturn(productResponseDTO);

        Page<ProductResponseDTO> responsePage = productService.getAllByStatus(Status.ACCEPTED, 0, 10);

        assertEquals(1, responsePage.getContent().size());
        assertEquals(product.getProductId(), responsePage.getContent().get(0).getProductId());
    }
}
