package com.bigbytepizza.model;

import java.util.ArrayList;

public class Pizza extends Product{
    private int size;
    private String crust;
    private boolean StuffedCrust;
    private ArrayList<Topping> toppings = new ArrayList<>();
    private ArrayList<String> sauce = new ArrayList<>();
    private ArrayList<String> sides = new ArrayList<>();

    public Pizza(String name, int size, String crust, boolean stuffedCrust) {
        super(name);
        this.size = size;
        this.crust = crust;
        StuffedCrust = stuffedCrust;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(ArrayList<Topping> toppings) {
        this.toppings = toppings;
    }

    public ArrayList<String> getSauce() {
        return sauce;
    }

    public void setSauce(ArrayList<String> sauce) {
        this.sauce = sauce;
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

    public boolean isStuffedCrust() {
        return StuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        StuffedCrust = stuffedCrust;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);

    }
    @Override
    public double getPrice() {
        return 0;
    }
}
