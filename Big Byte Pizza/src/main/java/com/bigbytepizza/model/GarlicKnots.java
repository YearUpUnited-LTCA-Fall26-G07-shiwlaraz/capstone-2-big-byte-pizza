package com.bigbytepizza.model;

import java.util.List;

public class GarlicKnots extends Product {
    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    private int size;
    public GarlicKnots(String name, int size) {
        super(name );
        this.size = size;
    }

    @Override
    public double getPrice() {
        List<String> size = List.of(
                "small", "medium, large, extra large"
        );
        List<Double> prices = List.of(
                3.99, 5.99, 6.99, 9.99
        );

        double price = 0;
        return price;



    }


}
