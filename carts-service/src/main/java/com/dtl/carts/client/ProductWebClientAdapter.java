package com.dtl.carts.client;

import com.dtl.carts.dtos.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class ProductWebClientAdapter implements ProductPort {

    private final WebClient.Builder webClient;

    @Override
    public ProductResponse findById(Long id) {
        return webClient.build()
                .get()
                .uri("http://products-service/api/v1/products/{id}", id)
                .retrieve()
                .onStatus(status -> status.isError(), response ->
                        response.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Error: " + body))
                )
                .bodyToMono(ProductResponse.class)
                .block();
    }
}
