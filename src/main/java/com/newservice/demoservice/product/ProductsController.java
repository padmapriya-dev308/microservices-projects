package com.newservice.demoservice.product;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductsController {

    private final ProductService service = new ProductService();

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest request) {

        String traceId = "REQ-" + System.currentTimeMillis();

        ScopedValue.where(Products.TRACE_ID, traceId).run(() -> {
            service.processProduct(request.name(), request.price());
        });

        return ResponseEntity.ok(
                new ProductResponse(
                        "SUCCESS",
                        "Product created successfully",
                        traceId
                )
        );
    }
}
