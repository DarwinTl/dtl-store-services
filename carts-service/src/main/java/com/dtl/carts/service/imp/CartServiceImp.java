package com.dtl.carts.service.imp;


import com.dtl.carts.client.ProductPort;
import com.dtl.carts.dtos.CartItemRequest;
import com.dtl.carts.dtos.CartResponse;
import com.dtl.carts.dtos.ProductResponse;
import com.dtl.carts.exceptions.EntityNotFoundException;
import com.dtl.carts.exceptions.InsufficientQuantityException;
import com.dtl.carts.mapper.CartMapper;
import com.dtl.carts.model.Cart;
import com.dtl.carts.model.CartItem;
import com.dtl.carts.repository.CartRepository;
import com.dtl.carts.service.CartService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartServiceImp implements CartService {

    private static final Logger logger = LoggerFactory.getLogger(CartServiceImp.class);

    private final CartRepository cartRepository;
    private final CartMapper cartMapper;
    private final ProductPort productPort;
    private final LoadBalancerClient client;
    private final Environment env;

    @Override
    public CartResponse getCart() {
        Optional<Cart> cart = cartRepository.findByUserId(1L);
        if (cart.isEmpty()) {
            return new CartResponse(null, 1L, null, BigDecimal.ZERO);
        }
        return cartMapper.toResponse(cartRepository.save(cart.get()));
    }

    @Override
    public CartResponse addProduct(CartItemRequest request) {

        Cart cart = cartRepository.findByUserId(1L).orElseGet(() -> {
            Cart newCart = new Cart();
            newCart.setUserId(1L);
            return cartRepository.save(newCart);
        });

        ProductResponse response = productPort.findById(request.getProductId());


        Optional<CartItem> existing = cart.getItems().stream()
                .filter(i -> i.getProductId().equals(response.getId())).findFirst();

        if (response.getStock().compareTo(request.getQuantity()) < 0) {
            throw new InsufficientQuantityException("Insufficient stock");
        }

        if (existing.isPresent()) {
            CartItem cartItem = existing.get();
            cartItem.setQuantity(cartItem.getQuantity().add(request.getQuantity()));
            cartItem.calculateSubtotal();
        } else {
            CartItem item = new CartItem();
            item.setCart(cart);
            item.setProductId(response.getId());
            item.setProductName(response.getName());
            item.setQuantity(request.getQuantity());
            item.setPrice(response.getPrice());
            item.calculateSubtotal();
            cart.getItems().add(item);
        }

        cart.setTotal(cart.getItems().stream().map(CartItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add));
        cartRepository.save(cart);
        return cartMapper.toResponse(cart);
    }

    @Override
    public CartResponse decreaseProduct(CartItemRequest request) {
        Cart cart = cartRepository.findByUserId(1L).orElseThrow(() -> new EntityNotFoundException("Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProductId().equals(request.getProductId())).findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        BigDecimal newQuantity = item.getQuantity().subtract(request.getQuantity());

        if (newQuantity.compareTo(BigDecimal.ZERO) <= 0) {
            cart.getItems().remove(item);
        } else {
            item.setQuantity(newQuantity);
            item.calculateSubtotal();
        }

        cart.setTotal(cart.getItems().stream().map(CartItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add));

        cartRepository.save(cart);
        return cartMapper.toResponse(cart);

    }

    @Override
    public CartResponse removeItem(Long productId) {
        Cart cart = cartRepository.findByUserId(1L).orElseThrow(() -> new EntityNotFoundException("Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProductId().equals(productId)).findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));
        cart.getItems().remove(item);
        cart.setTotal(cart.getItems().stream().map(CartItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add));
        cartRepository.save(cart);
        return cartMapper.toResponse(cart);
    }

    @PostConstruct
    public void test() {
        ServiceInstance instance = client.choose("msvc-products");
        logger.info("INSTANCE: {}", instance);
    }


    @PostConstruct
    public void debug() {
        System.out.println("PROFILES: " + Arrays.toString(env.getActiveProfiles()));
        System.out.println("CONFIG: " + env.getProperty("spring.cloud.loadbalancer.instances.msvc-products[0].uri"));
    }

}
