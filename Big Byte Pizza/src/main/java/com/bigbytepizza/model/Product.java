package com.bigbytepizza.model;

public abstract class Product implements Items {
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Product(String name) {
        this.name = name;
    }
    public abstract double getPrice();


}
