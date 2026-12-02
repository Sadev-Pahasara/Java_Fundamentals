package Loops;

import java.util.Scanner;

public class UserDAta {
	
	public static void main(String [] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter Number: ");
		int x = input.nextInt();
		
		
		int multiplication = 0;
		
		for (int i = 1; i<=10; i++) {
			
			multiplication = x * i;
			
			System.out.println( x +" X " + i + " = " + multiplication);
		}
		
		
		input.close();
	}

	}
