package com.bigbytepizza.service;

import com.bigbytepizza.model.Product;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class Order {

    private ArrayList<Product> products = new ArrayList<>();
    private LocalDateTime localDateTime = LocalDateTime.now();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public double getTotalPrice() {
        double total = 0;

        for (Product product : products) {
            total += product.getPrice();
        }

        return total;
    }

    public void clearOrder() {
        products.clear();
        localDateTime = LocalDateTime.now();
    }
}