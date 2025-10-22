package com.codegnan.assignment6;

import java.util.Scanner;

public class WeatherAlertSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();
        int temp = sc.nextInt();

        switch (code) {
            case 1:
                System.out.println("Sunny");
                break;
            case 2:
                System.out.println("Rainy");
                break;
            case 3:
                if (temp < 10) {
                    System.out.println("Severe Warning");
                } else {
                    System.out.println("Stormy");
                }
                break;
            default:
                System.out.println("Invalid Condition");
        }

        sc.close();
    }
}
