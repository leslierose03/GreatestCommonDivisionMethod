
import java.awt.*;
import java.util.Scanner;

public class GreatestCommonDivisorMethod {
    /**
     * Main method3
     *
     */
    public static void main(String[] args) {
        // Create a Scanner
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter two integers
        System.out.print("Enter first integer: ");
        int n1 = input.nextInt();
        System.out.print("Enter second integer: ");
        int n2 = input.nextInt();

        class Test {
            public static void main(String[] args) {
                // Initialize times
                int times = 3;
                System.out.println("Before the call,"
                        + " variable times is " + times);
                // Invoke nPrintln and display times
                nPrintln("Welcome to Java!", times);
                System.out.println("After the call,"
                        + " variable times is " + times);
            }
            // Print the message n times
            public static void nPrintln(
                    String message, int n) {
                while (n > 0) {
                    System.out.println("n = " + n);
                    System.out.println(message);

                }
            }
        }

        class Essaie {
            public static void main(String[] args) {
                int i = 0;
                while (i <= 4) {
                    method1(i);
                    i++;
                }
                System.out.println("i is " + i);
            }

            public static void method1(int i) {
                do {
                    if (i % 3 != 0)
                        System.out.print(i + " ");
                }
                while (i >= 1);
                System.out.println();
            }
        }


        System.out.println("The greatest common divisor for " + n1 + " and " + n2 + " is " + gcd(n1, n2));
    }

    /**
     * Return the gcd of two integers
     */
    public static int gcd(int n1, int n2) {
        int gcd = 1; // Initial gcd is 1
        int k = 2; // Possible gcd

        while (k <= n1 && k <= n2) {
            if (n1 % k == 0 && n2 % k == 0)
                gcd = k; // Update gcd
            k++;
        }
        return gcd; // Return gcd
    }
}
