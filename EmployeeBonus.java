package com.codegnan.assignment6;

import java.util.Scanner;
  public class EmployeeBonus {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int code =sc.nextInt();
		int salary =sc.nextInt();
		int bonus = 0;
		
		switch (code) {
		case 1:
			bonus =(int)(salary * 0.10);
			System.out.println(bonus);
			break;
			
		case 2:
			bonus =(int)(salary * 0.05);
			System.out.println(bonus);
			break;
			
		case 3:
			bonus = 500;
			System.out.println(bonus);
		    break;
			
			default:
				System.out.println("Invalid Role");
		}
		
sc.close();
	}

}
