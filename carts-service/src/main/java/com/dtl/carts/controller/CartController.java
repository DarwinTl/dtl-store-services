package com.dtl.carts.controller;


import com.dtl.carts.dtos.CartItemRequest;
import com.dtl.carts.dtos.CartResponse;
import com.dtl.carts.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<CartResponse> getCart() {
        return ResponseEntity.ok(cartService.getCart());
    }

    @PostMapping
    public ResponseEntity<CartResponse> createCart() {
        return ResponseEntity.ok(cartService.getCart());
    }

    @PostMapping("/add-product")
    public ResponseEntity<CartResponse> addProduct(@Valid @RequestBody CartItemRequest request) {
        return ResponseEntity.ok(cartService.addProduct(request));
    }

    @PostMapping("/reduce-product")
    public ResponseEntity<CartResponse> reduceProduct(@Valid @RequestBody CartItemRequest request) {
        return ResponseEntity.ok(cartService.decreaseProduct(request));
    }

    @DeleteMapping("/delete/item/{id}")
    public ResponseEntity<CartResponse> deleteItem(@PathVariable Long id) {
        return ResponseEntity.ok(cartService.removeItem(id));
    }
}
