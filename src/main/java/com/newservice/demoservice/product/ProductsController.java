package com.newservice.demoservice.product;

public class ProductsController {

    private final ProductService service = new ProductService();

    public void createProduct(String name, double price) {

        // Generate request trace ID
        String traceId = "REQ-" + System.currentTimeMillis();

        // Bind Scoped Value (Java 25 feature)
        ScopedValue.where(Products.TRACE_ID, traceId).run(() -> {

            IO.println("Incoming request for product creation...");
            service.processProduct(name, price);

        });
    }
}
