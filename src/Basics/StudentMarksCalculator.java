package Basics;

import java.util.Scanner;

public class StudentMarksCalculator {
	
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		
		//student Details
		System.out.print("Enter Your Name: ");
		String name = input.nextLine();		
		

		System.out.print("Enter Your Maths Marks: ");
		int sub1 = input.nextInt();
		

		System.out.print("Enter Your Science Marks: ");
		int sub2 = input.nextInt();
		

		System.out.print("Enter Your English Marks: ");
		int sub3 = input.nextInt();
		
		
		// calculations
		
		int total = sub1 + sub2 + sub3;
		double avg = total/03;	
		
		
		//determine grades
		char grade;
			
		if(avg >= 75) {
			grade = 'A';
		}
		else if(avg >= 65){
			grade = 'B';
		}
		else if(avg >= 45){
			grade = 'C';
		}
		else {
			grade = 'F';
		}
				
		//display results
		System.out.println("\n----Student Results----");
		System.out.println("Student Name: " + name);
		System.out.println("Total Marks: " + total);
		System.out.println("Average Marks: " + avg);
		System.out.println("Student Grade: " + grade);
				
		input.close();
				
	}

}
