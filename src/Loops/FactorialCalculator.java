package Loops;

import java.util.Scanner;

public class FactorialCalculator {

	public static void main (String [] args) {
		
		Scanner input = new Scanner(System.in);

        // Get data from User
		
        System.out.print("Enter Number: ");
        int number = input.nextInt();
        
        // calculate factorial
        
        int factorial = 1;
        for(int i = 1; i <= number; i++) {
            factorial = factorial * i;
        }
        
        // display output
        
        System.out.print("Factorial is = " + factorial);
        
        input.close();
		
	}
}
