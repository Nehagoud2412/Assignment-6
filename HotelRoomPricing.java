package com.codegnan.assignment6;

import java.util.Scanner;

public class HotelRoomPricing {
public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int room = sc.nextInt();
		int season = sc.nextInt();
		int price = 0;
		
		switch(room) {
		case 1: //Standard room
			if ( season == 1)
			price =100; // peak
			else if(season ==2)
			price =80; //off peak
			else {
				System.out.println("Invalid Input");
				return;
			}
			System.out.println("$" + price);
			break;
			
		case 2: //Deluxe room
			if ( season == 1)
				price =200; // peak
			else if(season ==2)
				price =150; // off peak
			else {
				System.out.println("Invalid Input");
				return;
			}
			System.out.println("$" +price);
			break;
			
			default:
				System.out.println("Invalid Input");
				
					}
		
			sc.close();
		}
		

}


