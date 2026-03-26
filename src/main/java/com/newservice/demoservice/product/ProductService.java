package com.newservice.demoservice.product;

public class ProductService {

    public void processProduct(String name, double price) {
        var product = new Products(name, price);

        IO.println("Processing products...");
        product.display();
    }
}
