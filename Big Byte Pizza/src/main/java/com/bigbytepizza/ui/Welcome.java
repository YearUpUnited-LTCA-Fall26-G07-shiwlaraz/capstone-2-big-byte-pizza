package com.bigbytepizza.ui;

public class Welcome {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String BOLD = "\u001B[1m";

    public static void display() {

        System.out.println(YELLOW + BOLD + """
                 ==========================================
                            BIG BYTE PIZZA
                     Big Flavors. Every Byte.
                 ==========================================
                """ + RESET);

        System.out.println(RED + """
                            ___________
                           /  o    o   \\
                          /    o        \\
                          \\      o      /
                           \\    o      /
                            \\         /
                             \\   o   /
                              \\     /
                               \\   /
                                \\ /
                                 V
                """ + RESET);

        System.out.println(GREEN +
                "       Welcome to Big Byte Pizza!" + RESET);

        System.out.println(YELLOW +
                "Fresh Ingredients | Hot Pizza | Happy Customers"
                + RESET);

        System.out.println(RED +
                "=========================================="
                + RESET);

        System.out.println(GREEN + "[1] Start New Order" + RESET);
        System.out.println(YELLOW + "[2] View Pizza Menu" + RESET);
        System.out.println(CYAN + "[3] About Us" + RESET);
        System.out.println(RED + "[0] Exit Application" + RESET);

        System.out.println("------------------------------------------");
        System.out.print("Enter your choice: ");
    }
}
