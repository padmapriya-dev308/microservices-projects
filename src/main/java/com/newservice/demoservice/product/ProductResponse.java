package com.newservice.demoservice.product;

public record ProductResponse(
        String status,
        String message,
        String traceId
) {}