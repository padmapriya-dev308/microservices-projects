package com.newservice.demoservice.product;
// 1. Module Import: No need for 10 separate import lines
import module java.base;

public class Products {

    // 2. Scoped Value: To hold the "Request-ID" for logging across the service
    public static final ScopedValue<String> TRACE_ID = ScopedValue.newInstance();

    private final String name;
    private final double price;

    public Products(String name, double price) {
        // Java 25: Logic BEFORE super()
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative!");
        super();
        this.name = name;
        this.price = price;

    }

    void display() {
        // 4. Scoped Value Access: Get the ID without passing it through every method
        String id = TRACE_ID.orElse("NO-ID");
        IO.println("[%s] Product: %s | Price: $%.2f".formatted(id, name, price));
    }

}
