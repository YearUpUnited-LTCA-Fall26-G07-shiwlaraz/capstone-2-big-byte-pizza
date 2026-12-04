package com.bigbytepizza.model.enums;

public enum Side {

    RED_PEPPER("Red Pepper", 0.00),
    PARMESAN("Parmesan", 0.00);

    private final String name;
    private final double price;

    Side(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
}
