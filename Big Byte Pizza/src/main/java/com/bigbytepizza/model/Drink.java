package com.bigbytepizza.model;

public class Drink extends Product {

    private String size;
    private int quantity;

    public Drink(String name, String size, int quantity) {
        super(name);
        this.size = size;
        this.quantity = quantity;
    }

    public String getSize() {
        return size;
    }
    public void setSize(String size) {
        this.size = size;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    @Override
    public double getPrice() {
        double price = 0;

        switch (size.toLowerCase()) {
            case "small":
                price = 2.00;
                break;
            case "medium":
                price = 2.50;
                break;
            case "large":
                price = 3.00;
                break;
        }

        return price * quantity;
    }
}