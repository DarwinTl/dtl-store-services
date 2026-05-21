package com.dtl.carts.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "cart_items")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;

    private String productName;
    private BigDecimal price;

    private BigDecimal quantity;
    private BigDecimal subtotal;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;

    public void calculateSubtotal() {
        if (price != null && quantity != null) {
            this.subtotal = price.multiply(quantity);
        }
    }

}
