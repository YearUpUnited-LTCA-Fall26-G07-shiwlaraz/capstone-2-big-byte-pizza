package com.bigbytepizza.model;

import com.bigbytepizza.model.enums.*;
import com.bigbytepizza.model.enums.Topping;
import java.util.ArrayList;

public class Pizza extends Product {

    private PizzaSize size;
    private Crust crust;
    private boolean stuffedCrust;
    private ArrayList<Side> sides = new ArrayList<>();
    private ArrayList<Topping> toppings = new ArrayList<>();
    private ArrayList<Sauce> sauces = new ArrayList<>();
    private ArrayList<Topping> extraToppings = new ArrayList<>();

    public Pizza(String name, PizzaSize size, Crust crust,
                 boolean stuffedCrust) {
        super(name);
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
    }

    public PizzaSize getSize() {
        return size;
    }

    public void setSize(PizzaSize size) {
        this.size = size;
    }

    public Crust getCrust() {
        return crust;
    }

    public void setCrust(Crust crust) {
        this.crust = crust;
    }
    public boolean isStuffedCrust() {
        return stuffedCrust;
    }
    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }
    public ArrayList<Side> getSides() {
        return sides;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public ArrayList<Sauce> getSauces() {
        return sauces;
    }

    public ArrayList<Topping> getExtraToppings() {
        return extraToppings;
    }

    public void addTopping(Topping topping) {
        if (!toppings.contains(topping)) {
            toppings.add(topping);
        }
    }

    public void addSauce(Sauce sauce) {
        sauces.add(sauce);
    }

    public void addSide(Side side) {
        sides.add(side);
    }

    public void addExtraTopping(Topping topping) {
        addTopping(topping);

        if (!extraToppings.contains(topping)) {
            extraToppings.add(topping);
        }
    }

    @Override
    public double getPrice() {
        double price = size.getPrice();

        if (stuffedCrust) {
            price += 2.99;
        }

        for (Topping topping : toppings) {
            price += topping.getPrice(size);
        }

        for (Topping topping : extraToppings) {
            price += topping.getExtraPrice(size);
        }

        for (Side side : sides) {
            price += side.getPrice();
        }

        return price;
    }
    public void removeTopping(Topping topping) {
        toppings.remove(topping);
        extraToppings.remove(topping);
    }
}

