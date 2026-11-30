package com.bigbytepizza.model;

import java.util.List;
import java.util.Locale;

public class GarlicKnots extends Product {

    private String size;
    private int quantity;
    public GarlicKnots(String name, String size, int quantity) {
        super(name);
        this.size = size;
        this.quantity = quantity;
    }

    @Override
    public double getPrice() {

        List<String> sizes = List.of(
                "small", "medium", "large", "extra large"
        );

        List<Double> prices = List.of(
                3.99, 5.99, 6.99, 9.99
        );

        double price = 0;

        if (sizes.stream().anyMatch(n -> n.equalsIgnoreCase(size))) {

            int index = sizes.indexOf(this.size.toLowerCase(Locale.ROOT));

            price = prices.get(index);

            if (quantity >= 1) {
            price = price * quantity;
            } else {
                price = 0;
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
