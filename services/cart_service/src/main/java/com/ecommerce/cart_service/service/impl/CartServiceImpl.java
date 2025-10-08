package com.ecommerce.cart_service.service.impl;

import com.ecommerce.cart_service.dto.request.CartItemsRequestDTO;
import com.ecommerce.cart_service.dto.response.CartItemsResponseDTO;
import com.ecommerce.cart_service.entity.Cart;
import com.ecommerce.cart_service.entity.CartItem;
import com.ecommerce.cart_service.exception.ResourceNotFoundException;
import com.ecommerce.cart_service.mapper.api.CartItemMapper;
import com.ecommerce.cart_service.repo.CartItemRepository;
import com.ecommerce.cart_service.repo.CartRepository;
import com.ecommerce.cart_service.service.api.CartService;
import com.ecommerce.cart_service.util.CartItemResponseHelper;
import com.ecommerce.cart_service.validator.api.BaseValidator;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
@Qualifier("CartService")
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemMapper cartItemMapper;
    private final BaseValidator<Cart, CartItemsRequestDTO, UUID> cartValidator;
    private final CartItemRepository cartItemRepository;
    private final S3Service s3Service;
    private final CartItemResponseHelper cartItemResponseHelper;

    public CartServiceImpl(CartRepository cartRepository,
                           @Qualifier("CartItemMapper") CartItemMapper cartItemMapper,
                           BaseValidator<Cart, CartItemsRequestDTO, UUID> cartValidator,
                           CartItemRepository cartItemRepository,
                           S3Service s3Service,
                           CartItemResponseHelper cartItemResponseHelper) {
        this.cartRepository = cartRepository;
        this.cartItemMapper = cartItemMapper;
        this.cartValidator = cartValidator;
        this.cartItemRepository = cartItemRepository;
        this.s3Service = s3Service;
        this.cartItemResponseHelper = cartItemResponseHelper;
    }

    @Override
    public CartItemsResponseDTO addItemToCart(CartItemsRequestDTO requestDTO, UUID userId) {
        log.info("Adding item to cart");

        String presignedUrl = requestDTO.getImgUrl();
        String objectKey = presignedUrl.substring(presignedUrl.lastIndexOf("/") + 1, presignedUrl.indexOf("?"));
        requestDTO.setImgUrl(objectKey);

        Cart cart = cartRepository.findByUserId(userId);
        if (cart == null) {
            cart = Cart.builder()
                    .userId(userId)
                    .createdAt(LocalDateTime.now().toString())
                    .updatedAt(LocalDateTime.now().toString())
                    .build();
            cart = cartRepository.save(cart);
        }

        cartValidator.addItem(cart, requestDTO);
        requestDTO.setCartId(cart.getCartId());

        CartItem cartItem = cartItemMapper.dtoToEntity(requestDTO);
        cartItem = cartItemRepository.save(cartItem);

        cart.setUpdatedAt(LocalDateTime.now().toString());
        cartRepository.save(cart);

        return cartItemResponseHelper.toCartItemResponseWithPresignedUrl(cartItem, false);
    }

    @Override
    public CartItemsResponseDTO updateItemInCart(int quantity, UUID userId, UUID itemId) {
        log.info("Updating cart item");

        Cart cart = cartRepository.findByUserId(userId);
        cartValidator.updateItem(cart, itemId);

        CartItem cartItem = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        cartItem.setQuantity(quantity);
        cartItem = cartItemRepository.save(cartItem);

        cart.setUpdatedAt(LocalDateTime.now().toString());
        cartRepository.save(cart);

        return cartItemResponseHelper.toCartItemResponseWithPresignedUrl(cartItem, false);
    }

    @Override
    public Boolean removeItemFromCart(UUID itemId, UUID userId) {
        log.info("Removing item from cart");

        Cart cart = cartRepository.findByUserId(userId);
        cartValidator.removeItem(cart, itemId);

        cartItemRepository.deleteById(itemId);

        cart.setUpdatedAt(LocalDateTime.now().toString());
        cartRepository.save(cart);

        return true;
    }

    @Override
    public List<CartItemsResponseDTO> getItemsFromCart(UUID userId) {
        log.info("Fetching cart items");

        Cart cart = cartRepository.findByUserId(userId);
        cartValidator.getItem(cart);

        List<CartItem> cartItems = cartItemRepository.findByCart_CartId(cart.getCartId());

        return cartItems.stream()
                .map(item -> cartItemResponseHelper.toCartItemResponseWithPresignedUrl(item, false))
                .collect(Collectors.toList());
    }

    @Override
    public CartItemsResponseDTO getItemDetails(UUID userId, UUID itemId) {
        log.info("Fetching cart item details");

        Cart cart = cartRepository.findByUserId(userId);
        cartValidator.getItemDetails(cart, itemId);

        CartItem cartItem = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        return cartItemResponseHelper.toCartItemResponseWithPresignedUrl(cartItem, false);

    }
}
