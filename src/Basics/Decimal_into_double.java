package Basics;

import java.util.Scanner;

public class Decimal_into_double {
	
	public static void main (String [] args) {
		Scanner input = new Scanner(System.in);
		
		//get integer value from User
		System.out.print("Enter An Integer Value: ");
		int number=input.nextInt();
		
		//convert integer value into double value
		double decimalnumber = (double) number;
		
		//display both values
		System.out.println("Integer value: " + number);
		System.out.println("Double value: " + decimalnumber);	
		
		input.close();
	}
}

