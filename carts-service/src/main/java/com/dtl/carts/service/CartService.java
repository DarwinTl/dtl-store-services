package com.dtl.carts.service;


import com.dtl.carts.dtos.CartItemRequest;
import com.dtl.carts.dtos.CartResponse;

public interface CartService {

    CartResponse getCart();

    CartResponse addProduct(CartItemRequest request);

    CartResponse decreaseProduct(CartItemRequest request);

    CartResponse removeItem(Long productId);

}
