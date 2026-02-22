package org.examples;
import java.util.Scanner;
public class inlab {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("num a: ");
            int a = sc.nextInt();
            System.out.print("num b: ");
            int b = sc.nextInt();
            System.out.println("Sum: " + (a + b));
            System.out.println("Difference: " + (a - b));
            System.out.println("Product: " + (a * b));
            if (b != 0) {
                System.out.println("Quotient: " + (a / b));
            } else {
                System.out.println("Cannot divide by zero.");
            }
        }
    }
