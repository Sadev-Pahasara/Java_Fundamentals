package Basics;

public class Star {

    public static void main(String[] args) {

        // First loop - Increasing pattern
        for(int i = 1; i <= 5; i++) {

            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // Second loop - Decreasing pattern
        for(int n = 4; n >= 1; n--) {

            for(int m = 1; m <= n; m++) {
                System.out.print("* ");
            }

            System.out.println();
        }
        
    }
}