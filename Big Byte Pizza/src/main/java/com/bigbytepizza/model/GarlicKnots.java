package com.bigbytepizza.model;

public class GarlicKnots extends Product {

    private int quantity;

    public GarlicKnots(String name, int quantity) {
        super(name);
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public double getPrice() {
        return 1.50 * quantity;
    }
}