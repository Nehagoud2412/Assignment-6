package com.codegnan.assignment6;

import java.util.Scanner;

public class RegionTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();
        int income = sc.nextInt();
        int tax = 0;

        switch (code) {
            case 1: // North
                tax = (int) (income * 0.05);
                System.out.println(tax);
                break;

            case 2: // South
                tax = (int) (income * 0.06);
                System.out.println(tax);
                break;

            case 3: // East
                tax = (int) (income * 0.07);
                System.out.println(tax);
                break;

            case 4: // West
                tax = (int) (income * 0.08);
                System.out.println(tax);
                break;

            default:
                System.out.println("Invalid Region");
        }

        sc.close();
    }
}
