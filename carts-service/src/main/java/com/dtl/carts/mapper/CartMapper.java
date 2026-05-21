package com.dtl.carts.mapper;


import com.dtl.carts.dtos.CartItemResponse;
import com.dtl.carts.dtos.CartResponse;
import com.dtl.carts.model.Cart;
import com.dtl.carts.model.CartItem;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CartMapper {

    public CartResponse toResponse(Cart cart) {

        CartResponse res = new CartResponse();
        res.setId(cart.getId());
        res.setUserId(cart.getUserId());
        res.setTotal(cart.getTotal());

        List<CartItemResponse> items = cart.getItems().stream()
                .map(this::toItemResponse)
                .toList();

        res.setItems(items);

        return res;
    }

    private CartItemResponse toItemResponse(CartItem item) {

        CartItemResponse res = new CartItemResponse();

        res.setProductId(item.getProductId());
        res.setProductName(item.getProductName());
        res.setPrice(item.getPrice());
        res.setQuantity(item.getQuantity());
        res.setSubtotal(item.getSubtotal());

        return res;
    }
}
