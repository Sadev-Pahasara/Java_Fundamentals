package Basics;

public class abc {

	public static void main(String [] args) {
		
		//outer loop
		
		for (int i = 1; i<=5; i++) {
			
			//inner loop
			
			for(int j = 1; j<= i; j++) {
				System.out.print ("* ");
			}
			
			//next line
			System.out.println();
		}
	}
}
