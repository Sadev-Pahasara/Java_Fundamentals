package Basics;

public class Operators {
	
	public static void main(String[] args) {

		//university student marks calculator.
		
		int sub1 = 75;
		int sub2 = 85;
		int sub3 = 90;
		String p;		
		boolean allSubjectsPassed = sub1 >= 40 && sub2 >= 40 && sub3 >= 40;
		
		// find total
		int total = sub1+sub2+sub3;
		
		// find avg
		double avg = total/3.0;
		
		// find pass or fail *Below both type 01 or type 02 can use. 
		
		//type 01
		if (avg>=75) {
			p = "pass";
		}
		else {
			p = "fail";
		}
		
		//type 02		
		boolean passed = avg>=75;
		
		// Calculate the remainder
		int reminder= total % 10 ;

		// Increase the total marks		
		int updatedtotal = total;
		updatedtotal += 5;
			
		System.out.println("Subject 1 Marks: " + sub1);
		System.out.println("Subject 2 Marks: " + sub2);
		System.out.println("Subject 3 Marks: " + sub3);
		System.out.println("\nTotal Marks: " + total);
		System.out.println("Average Mark: " + avg);
		System.out.println("Average >= 75: " + passed);
		System.out.println("All Subjects Pass: " + allSubjectsPassed);
		System.out.println("\nRemainder: " + reminder);
		System.out.println("Updated Total: " + updatedtotal);

	}
}
