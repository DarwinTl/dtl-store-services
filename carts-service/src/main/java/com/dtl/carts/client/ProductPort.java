package com.dtl.carts.client;

import com.dtl.carts.dtos.ProductResponse;


public interface ProductPort {

    ProductResponse findById(Long id);

}
