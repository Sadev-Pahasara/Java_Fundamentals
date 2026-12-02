package Basics;

import java.util.Scanner;

public class ResultManagement {
	public static void main(String [] args) {
		Scanner input = new Scanner(System.in);
		
		//declare variables 
		int marks;
		
		//get data from user. 
		System.out.print("Enter Student marks: ");
		marks = input.nextInt();
		

		char grade = 0;
		
		if (marks < 0 || marks > 100) {
		    System.out.println("Invalid Marks");
		}
		else if (marks >= 75) {
		    grade = 'A';
		}
		else if (marks >= 65) {
		    grade = 'B';
		}
		else if (marks >= 50) {
		    grade = 'C';
		}
		else if (marks >= 40) {
		    grade = 'S';
		}
		else {
		    grade = 'F';
		}

		if (marks >= 0 && marks <= 100) {
		    System.out.println("Student Grade: " + grade);
		}
		
		
		//get Attendance data
		
		int attendance = 0;
		
			System.out.print("Enter student attendance Percentage: ");
			attendance = input.nextInt();
		
			if (attendance < 0 || attendance > 100) {
			    System.out.println("Invalid Attendance");
			}
			else if (marks >= 40 && attendance >= 80) {
			    System.out.println("Eligible for Final Results");
			}
			else {
			    System.out.println("Not Eligible for Final Results");
			}
		
			input.close();
	}
}
