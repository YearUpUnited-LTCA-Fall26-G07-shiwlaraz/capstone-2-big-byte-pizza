package com.bigbytepizza.model;

import java.util.ArrayList;
import java.util.List;

public class Pizza extends Product{
    private int size;
    private String crust;
    private boolean stuffedCrust;
    private ArrayList<Topping> toppings = new ArrayList<>();
    private ArrayList<String> sauces = new ArrayList<>();
    private ArrayList<String> sides = new ArrayList<>();

    public Pizza(String name, int size, String crust, boolean stuffedCrust) {
        super(name);
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(ArrayList<Topping> toppings) {
        this.toppings = toppings;
    }

    public ArrayList<String> getSauce() {
        return sauces;
    }

    public void setSauce(ArrayList<String> sauce) {
        this.sauces= sauce;
    }

    public ArrayList<String> getSides() {
        return sides;
    }

    public void setSides(ArrayList<String> sides) {
        this.sides = sides;
    }


    public Pizza(String name) {
        super(name);
    }
    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String getCrust() {
        return crust;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        stuffedCrust = stuffedCrust;
    }
    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);

    }

    @Override
    public double getPrice() {
        List<Integer> sizes = List.of(
                8, 10, 12, 14
        );

        List<Double> pizzaPrices = List.of(
                7.99, 10.99, 13.99, 16.99
        );

        double price = 0;

        for (int i = 0; i < sizes.size(); i++) {
            if (size == sizes.get(i)) {
                int index = sizes.indexOf(this.size);
                price = pizzaPrices.get(index);
                if (stuffedCrust == true) {
                    price += 2.99;
                }
                if (sauces.size() > 1) {
                    price += (sauces.size() - 1) * 0.50 ;
                }

                break;
             }

        }

        return price ;
    }
    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

}
