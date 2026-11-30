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


    @Override
    public double getPrice() {
        List<Integer> sizes = List.of(
                8, 10, 12, 14
        );

        List<Double> pizzaPrices = List.of(
                7.99, 10.99, 13.99, 16.99
        );
        List<String> sidesList = List.of(
                "Garlic Bread", "Cheesy Bread", "Breadsticks", "Mozzarella Sticks",
                "French Fries", "Cheese Fries", "Onion Rings", "Buffalo Wings", "BBQ Wings",
                "Boneless Wings", "Chicken Nuggets", "Chicken Tenders", "Jalapeno Poppers", "Potato Wedges",
                "Caesar Salad", "Garden Salad", "Mac and Cheese", "Fried Mushrooms", "Meatballs"
        );
        List<Double> sidesPrices = List.of(3.99, 5.99, 4.49, 6.99, 3.99, 5.99, 4.99, 8.99,
                8.99, 7.99, 5.99, 7.99, 5.99, 4.49, 5.49, 4.99, 5.99, 5.49, 6.99
        );


        List<String> toppingsList = List.of(
                "Pepperoni", "Sausage", "Bacon", "Ham", "Chicken", "Ground Beef", "Salami",
                "Mozzarella", "Cheddar", "Parmesan", "Provolone", "Feta", "Mushrooms", "Onions", "Green Peppers",
                "Black Olives", "Jalapenos", "Pineapple", "Spinach", "Tomatoes", "Banana Peppers", "Broccoli", "Garlic", "Red Onions"
        );
        List<Double> toppingsPrices = List.of(
                1.50, 1.50, 1.75, 1.50, 1.75, 1.50, 1.50, 1.00, 1.00, 1.00, 1.00, 1.25,
                0.75, 0.75, 0.75, 0.75, 0.75, 0.75, 0.75, 0.75, 0.75, 0.75, 0.75, 0.75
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
             }

        }
        for (int j = 0; j < sides.size(); j++) {
            String sideName = sides.get(j);

            if (sidesList.contains(sideName)) {
                int sideIndex = sidesList.indexOf(sideName);
                price += sidesPrices.get(sideIndex);
            }
        }
        for (int k = 0; k < toppings.size(); k++) {
            String toppingName = toppings.get(k).getName();

            if (toppingsList.contains(toppingName)) {
                int toppingIndex = toppingsList.indexOf(toppingName);
                price += toppingsPrices.get(toppingIndex);
            }
        }

        return price ;
    }
    public void addSauce(String sauce) {
        sauces.add(sauce);
    }
    public void addSide(String side) {
        sides.add(side);
    }
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "size=" + size +
                ", crust='" + crust + '\'' +
                ", stuffedCrust=" + stuffedCrust +
                ", toppings=" + toppings +
                ", sauces=" + sauces +
                ", sides=" + sides +
                '}';
    }
}
