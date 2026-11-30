package com.bigbytepizza.model;

import java.util.List;
import java.util.Locale;

public class Drink extends Product{
    private String size;
    private int quantity;

    public Drink(String name, String size, int quantity) {
        super(name);
        this.size = size;
        this.quantity = quantity;
    }
    @Override
    public double getPrice() {
        List<String> drinkNames = List.of(
                        "Coca-Cola", "Diet Coke", "Pepsi", "Sprite",
                "Fanta Orange", "Mountain Dew", "Lemonade", "Iced Tea"
                );
        List<String> sizes = List.of(
                "small",
                "medium",
                "large",
                "extra large"
        );
        List<Double> drinkPrices = List.of(
                1.50,
                2.00,
                2.50,
                3.00
        );

        double price = 0;
        String name = super.getName();
        if (drinkNames.stream().anyMatch(n -> n.equalsIgnoreCase(name))) {
            int index = sizes.indexOf(this.size.trim().toLowerCase());
            if (index != -1) {
                price = drinkPrices.get(index);
                if (name.matches("(?i)Lemonade|Iced Tea")) {
                    price += 0.50;
                }
            }
            if (quantity >= 1) {
                price = price * quantity;
            }else {
                price = 0.00;
            }
        }
        return price;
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
}

