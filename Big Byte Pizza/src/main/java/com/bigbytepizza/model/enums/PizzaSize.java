package com.bigbytepizza.model.enums;

public enum PizzaSize {

    SMALL(8, 8.50),
    MEDIUM(12, 12.00),
    LARGE(16, 16.50);

    private final int size;
    private final double price;

    PizzaSize(int size, double price) {
        this.size = size;
        this.price = price;
    }

    public int getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }
}