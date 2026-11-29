package com.bigbytepizza.model;

import java.util.List;
import java.util.Locale;

public class GarlicKnots extends Product {

    private String size;
    public GarlicKnots(String name, String size) {
        super(name);
        this.size = size;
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
            int index = sizes.indexOf(this.size.toLowerCase());
            price = prices.get(index);
        }


        return price;
    }
    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }
}
