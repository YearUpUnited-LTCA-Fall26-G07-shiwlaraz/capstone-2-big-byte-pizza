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


        Order ord = new Order();

        Pizza piz = new Pizza("Pepperoni", 14, "thin", false);
        Pizza piz1 = new Pizza("Pepperoni", 12, "thin", false);
        GarlicKnots knots = new GarlicKnots("GarlicKnots", "small", 1);
        Drink drink = new Drink("Coca-cola", "small", 5);
        ord.addProduct(piz1);
        ord.addProduct(piz);
        ord.addProduct(knots);
        ord.addProduct(drink);
        Receipt receipt = new Receipt();

        System.out.println(receipt.generateReceipt(ord));

        receipt.writeReceipt(ord);

    }

}

