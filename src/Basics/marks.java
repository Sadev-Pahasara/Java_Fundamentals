package Basics;

import java.util.Scanner;

public class marks {
	
	public static void main (String [] args) {
		Scanner input = new Scanner(System.in);
		
		
		//Details
		System.out.print("Enter Student Name: ");
		String name = input.nextLine();
		
		//Subject marks
		System.out.print("Enter Subject 1 marks: ");
		int sub1 = input.nextInt();
		
		System.out.print("Enter Subject 2 marks: ");
		int sub2 = input.nextInt();
		
		System.out.print("Enter Subject 3 marks: ");
		int sub3 = input.nextInt();
		
		//calculate Total and Avg
		int Total = sub1 + sub2 + sub3;
		double average = Total/3.0;
		
		//determine grades
		char grade;
		
		if(average > 75) {
			grade = 'A';
		}
		else if(average > 65){
			grade = 'B';
		}
		else if(average > 45){
			grade = 'C';
		}
		else {
			grade = 'F';
		}
		
		//display results
		System.out.println("\n----Student Results----");
		System.out.println("Student Name: " + name);
		System.out.println("Total Marks: " + Total);
		System.out.println("Average Marks: " + average);
		System.out.println("Student Grade: " + grade);
		
		input.close();
	}

}
