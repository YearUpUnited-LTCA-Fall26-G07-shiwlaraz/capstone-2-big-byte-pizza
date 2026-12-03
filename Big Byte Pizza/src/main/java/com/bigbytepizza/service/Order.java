package com.bigbytepizza.service;
import java.time.LocalDateTime;
import java.util.ArrayList;

import com.bigbytepizza.model.Product;

public class Order {
    private ArrayList<Product> products = new ArrayList<>();;
    private LocalDateTime localDateTime = LocalDateTime.now();

    public Order()  {
        this.localDateTime = localDateTime;
        this.products = products;

    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }
    public void addProduct(Product product) {
        products.add(product);
    }
    public void removeProduct(Product product) {
        products.remove(product);
    }
    public double getTotalPrice () {
        double total = 0;

        for (Product prod : products) {
            total += prod.getPrice();
        }
        return total;
    }
    public void clearOrder() {
        products.clear();
        localDateTime = LocalDateTime.now();
    }

}
