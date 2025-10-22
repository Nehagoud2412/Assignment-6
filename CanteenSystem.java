package com.codegnan.assignment6;

import java.util.Scanner;

public class CanteenSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int TEA_PRICE = 10;
        final int COFFEE_PRICE = 15;
        final int SAMOSA_PRICE = 20;
        final double TAX_RATE = 0.05;

        int teaQty = 0, coffeeQty = 0, samosaQty = 0;

        while (true) {
            System.out.println("\n||=========== CANTEEN MENU ===========||");
            System.out.println("1. View Menu");
            System.out.println("2. Order Items");
            System.out.println("3. View Bill");
            System.out.println("4. Checkout and Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- MENU ---");
                    System.out.println("1. Tea    --------  ₹10");
                    System.out.println("2. Coffee --------  ₹15");
                    System.out.println("3. Samosa --------  ₹20");
                    break;

                case 2:
                    System.out.print("Enter item number to order (1-3): ");
                    int item = sc.nextInt();
                    if (item < 1 || item > 3) {
                        System.out.println("Invalid item number.");
                        break;
                    }
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    if (qty <= 0) {
                        System.out.println("Quantity must be greater than 0.");
                        break;
                    }
                    switch (item) {
                        case 1:
                            teaQty += qty;
                            System.out.println(qty + " Tea(s) added.");
                            break;
                        case 2:
                            coffeeQty += qty;
                            System.out.println(qty + " Coffee(s) added.");
                            break;
                        case 3:
                            samosaQty += qty;
                            System.out.println(qty + " Samosa(s) added.");
                            break;
                    }
                    break;

                case 3:
                    double teaCost = teaQty * TEA_PRICE;
                    double coffeeCost = coffeeQty * COFFEE_PRICE;
                    double samosaCost = samosaQty * SAMOSA_PRICE;
                    double subtotal = teaCost + coffeeCost + samosaCost;
                    double tax = subtotal * TAX_RATE;
                    double total = subtotal + tax;

                    System.out.println("\n--- BILL ---");
                    if (teaQty > 0)
                        System.out.println("Tea x" + teaQty + " = ₹" + (int)teaCost);
                    if (coffeeQty > 0)
                        System.out.println("Coffee x" + coffeeQty + " = ₹" + (int)coffeeCost);
                    if (samosaQty > 0)
                        System.out.println("Samosa x" + samosaQty + " = ₹" + (int)samosaCost);
                    System.out.println("Subtotal = ₹" + (int)subtotal);
                    System.out.println("Tax (5%) = ₹" + tax);
                    System.out.println("Total = ₹" + total);
                    break;

                case 4:
                    System.out.println("Thank you! Exiting system");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }
}
