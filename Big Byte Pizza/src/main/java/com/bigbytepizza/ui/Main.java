package com.bigbytepizza.ui;

import com.bigbytepizza.model.Drink;
import com.bigbytepizza.model.GarlicKnots;
import com.bigbytepizza.model.Pizza;
import com.bigbytepizza.model.Product;
import com.bigbytepizza.service.Order;
import com.bigbytepizza.service.Receipt;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Welcome wel = new Welcome();
        wel.display();
        UserInterface ui = new UserInterface();
        ui.display();



    }

}

