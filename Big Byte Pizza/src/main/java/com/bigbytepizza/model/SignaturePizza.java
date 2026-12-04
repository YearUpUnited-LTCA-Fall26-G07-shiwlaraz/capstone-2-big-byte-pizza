package com.bigbytepizza.model;

import com.bigbytepizza.model.enums.*;
import com.bigbytepizza.model.enums.Topping;
import com.bigbytepizza.model.enums.*;

public class SignaturePizza extends Pizza {

    public SignaturePizza(String name, PizzaSize size,
                          Crust crust, boolean stuffedCrust) {
        super(name, size, crust, stuffedCrust);}

    public static SignaturePizza margherita() {
        SignaturePizza pizza = new SignaturePizza(
                "Margherita",
                PizzaSize.MEDIUM,
                Crust.REGULAR,
                false
        );
        pizza.addTopping(Topping.MOZZARELLA);
        pizza.addTopping(Topping.TOMATOES);
        pizza.addTopping(Topping.BASIL);

        pizza.addSauce(Sauce.MARINARA);
        pizza.addSauce(Sauce.OLIVE_OIL);
        return pizza;
    }

    public static SignaturePizza veggie() {
        SignaturePizza pizza = new SignaturePizza(
                "Veggie Pizza",
                PizzaSize.SMALL,
                Crust.REGULAR,
                false);
        pizza.addTopping(Topping.BELL_PEPPERS);
        pizza.addTopping(Topping.SPINACH);
        pizza.addTopping(Topping.OLIVES);
        pizza.addTopping(Topping.ONIONS);
        pizza.addTopping(Topping.MOZZARELLA);

        pizza.addSauce(Sauce.MARINARA);

        return pizza;
    }
}
