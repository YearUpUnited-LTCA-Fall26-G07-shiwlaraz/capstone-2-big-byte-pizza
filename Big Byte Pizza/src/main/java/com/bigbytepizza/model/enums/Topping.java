package com.bigbytepizza.model.enums;

public enum Topping {

    PEPPERONI("Pepperoni", ToppingCategory.MEAT),
    SAUSAGE("Sausage", ToppingCategory.MEAT),
    HAM("Ham", ToppingCategory.MEAT),
    BACON("Bacon", ToppingCategory.MEAT),
    CHICKEN("Chicken", ToppingCategory.MEAT),
    MEATBALL("Meatball", ToppingCategory.MEAT),

    MOZZARELLA("Mozzarella", ToppingCategory.CHEESE),
    PARMESAN("Parmesan", ToppingCategory.CHEESE),
    RICOTTA("Ricotta", ToppingCategory.CHEESE),
    GOAT_CHEESE("Goat Cheese", ToppingCategory.CHEESE),
    FETA("Feta", ToppingCategory.CHEESE),

    ONIONS("Onions", ToppingCategory.REGULAR),
    MUSHROOMS("Mushrooms", ToppingCategory.REGULAR),
    BELL_PEPPERS("Bell Peppers", ToppingCategory.REGULAR),
    OLIVES("Olives", ToppingCategory.REGULAR),
    TOMATOES("Tomatoes", ToppingCategory.REGULAR),
    SPINACH("Spinach", ToppingCategory.REGULAR),
    BASIL("Basil", ToppingCategory.REGULAR),
    PINEAPPLE("Pineapple", ToppingCategory.REGULAR),
    ANCHOVIES("Anchovies", ToppingCategory.REGULAR);

    private final String name;
    private final ToppingCategory category;

    Topping(String name, ToppingCategory category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public ToppingCategory getCategory() {
        return category;
    }

    public double getPrice(PizzaSize size) {

        switch (category) {

            case MEAT:
                switch (size) {
                    case SMALL:
                        return 1.00;
                    case MEDIUM:
                        return 2.00;
                    case LARGE:
                        return 3.00;
                }
                break;

            case CHEESE:
                switch (size) {
                    case SMALL:
                        return 0.75;
                    case MEDIUM:
                        return 1.50;
                    case LARGE:
                        return 2.25;
                }
                break;

            case REGULAR:
                return 0.00;
        }

        return 0.00;
    }

    public double getExtraPrice(PizzaSize size) {

        switch (category) {

            case MEAT:
                switch (size) {
                    case SMALL:
                        return 0.50;
                    case MEDIUM:
                        return 1.00;
                    case LARGE:
                        return 1.50;
                }
                break;
            case CHEESE:
                switch (size) {
                    case SMALL:
                        return 0.30;
                    case MEDIUM:
                        return 0.60;
                    case LARGE:
                        return 0.90;
                }
                break;
            case REGULAR:
                return 0.00;
        }
        return 0.00;
    }
}