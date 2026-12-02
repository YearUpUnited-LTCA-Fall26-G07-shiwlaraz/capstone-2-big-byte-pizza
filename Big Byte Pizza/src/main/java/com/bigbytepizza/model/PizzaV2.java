package com.bigbytepizza.model;

import javax.print.attribute.standard.Sides;
import java.util.ArrayList;

public class PizzaV2 extends Product {

    private PizzaSize size;
    private String crust;
    private boolean stuffedCrust;
    private ArrayList<Side> sides = new ArrayList<>();
    private ArrayList<Topping> toppings = new ArrayList<>();
    private ArrayList<Sauce> sauces = new ArrayList<>();

    public enum PizzaSize {

        SMALL(8, 7.99),
        MEDIUM(10, 10.99),
        LARGE(12, 13.99),
        EXTRA_LARGE(14, 16.99);

        private final int size;
        private final double price;

        PizzaSize(int size, double price) {
            this.size = size;
            this.price = price;
        }

        public int getSize() {
            return size;
        }

        public double getPrice() {
            return price;
        }
    }
    public enum Side {
        GARLIC_BREAD("Garlic Bread", 3.99),
        CHEESY_BREAD("Cheesy Bread", 5.99),
        BREADSTICKS("Breadsticks", 4.49),
        MOZZARELLA_STICKS("Mozzarella Sticks", 6.99),
        FRENCH_FRIES("French Fries", 3.99),
        CHEESE_FRIES("Cheese Fries", 5.99),
        ONION_RINGS("Onion Rings", 4.99),
        BUFFALO_WINGS("Buffalo Wings", 8.99),
        BBQ_WINGS("BBQ Wings", 8.99),
        BONELESS_WINGS("Boneless Wings", 7.99),
        CHICKEN_NUGGETS("Chicken Nuggets", 5.99),
        CHICKEN_TENDERS("Chicken Tenders", 7.99),
        JALAPENO_POPPERS("Jalapeno Poppers", 5.99),
        POTATO_WEDGES("Potato Wedges", 4.49),
        CAESAR_SALAD("Caesar Salad", 5.49),
        GARDEN_SALAD("Garden Salad", 4.99),
        MAC_AND_CHEESE("Mac and Cheese", 5.99),
        FRIED_MUSHROOMS("Fried Mushrooms", 5.49),
        MEATBALLS("Meatballs", 6.99);

        private final String name;
        private final double price;

        Side(String name, double price) {
            this.name = name;
            this.price = price;
        }
        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

    }
    public enum Topping{
        PEPPERONI("Pepperoni", 1.50),
        SAUSAGE("Sausage", 1.50),
        BACON("Bacon", 1.75),
        HAM("Ham", 1.50),
        CHICKEN("Chicken", 1.75),
        GROUND_BEEF("Ground Beef", 1.50),
        SALAMI("Salami", 1.50),
        MOZZARELLA("Mozzarella", 1.00),
        CHEDDAR("Cheddar", 1.00),
        PARMESAN("Parmesan", 1.00),
        PROVOLONE("Provolone", 1.00),
        FETA("Feta", 1.25),
        MUSHROOMS("Mushrooms", 0.75),
        ONIONS("Onions", 0.75),
        GREEN_PEPPERS("Green Peppers", 0.75),
        BLACK_OLIVES("Black Olives", 0.75),
        JALAPENOS("Jalapenos", 0.75),
        PINEAPPLE("Pineapple", 0.75),
        SPINACH("Spinach", 0.75),
        TOMATOES("Tomatoes", 0.75),
        BANANA_PEPPERS("Banana Peppers", 0.75),
        BROCCOLI("Broccoli", 0.75),
        GARLIC("Garlic", 0.75),
        RED_ONIONS("Red Onions", 0.75);

        private final String name;
        private final double price;

        Topping(String name, double price) {
            this.name = name;
            this.price = price;

        }
        public String getName() {
            return name;
        }
        public double getPrice() {
            return price;
        }
    }

    public enum Sauce{
        TOMATO,
        BBQ,
        GARLIC,
        ALFREDO,
        BUFFALO,
        RANCH,
        PESTO,
        MARINARA


    }
    public void addSauce(Sauce sauce) {
        sauces.add(sauce);
    }

    public ArrayList<Sauce> getSauces() {
        return sauces;
    }
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }


    public PizzaV2(String name, PizzaSize size,
                   String crust, boolean stuffedCrust) {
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
    public String getCrust() {
        return crust;
    }

    public void setCrust(String crust) {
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

    public void setSides(ArrayList<Side> sides) {
        this.sides = sides;
    }

    public void addSide(Side side) {
        sides.add(side);
    }
    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(ArrayList<Topping> toppings) {
        this.toppings = toppings;
    }

    @Override
    public double getPrice() {
        double price = size.getPrice();

        if (stuffedCrust) {
            price += 2.99;
        }
        for (int i = 0; i < sides.size(); i++) {
            price +=  sides.get(i).getPrice();
        }
        for (int j = 0; j < toppings.size(); j++)
            price += toppings.get(j).getPrice();

        if (sauces.size() > 1) {
            price += (sauces.size() - 1) * 0.50;
        }

        return price;
    }
}