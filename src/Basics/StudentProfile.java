package Basics;

public class StudentProfile {

	public static void main(String[] args) {
		
		//Student Details
		String name = "Enzo Ferrari";
		String sid = "00010"; //when writing a ID use String instead using int if it is long one. cause if i use int for this it's output = 8 not 00010
		int age = 21;
		double height = 1.7;
		char grade = 'A';
		boolean isEnrolled = true;
		
		//display Details 
		System.out.println("Student Name: " + name);
		System.out.println("Student ID: " + sid);
		System.out.println("Student Age: " + age);
		System.out.println("Student Height: " + height);
		System.out.println("Student Grade: " + grade);
		System.out.println("Is Student Currently Enrolled: " + isEnrolled);
		
		// bonus  challenge. 
		int Newage = age+5;
		System.out.println("\nAfter Five Years: " + Newage);
		
	}
}
