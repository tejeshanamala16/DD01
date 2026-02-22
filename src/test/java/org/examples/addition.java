package org.examples;

public class addition {
        public static int addNumbers(int a, int b) {
            return a + b;
        }

        public static void main(String[] args) {
            int[][] testCases = {
                    {2, 3},
                    {0, 0},
                    {-2, -3},
                    {-5, -10},
                    {-5, 3},
                    {0, -2}
            };
            for (int i = 0; i < testCases.length; i++) {
                int a = testCases[i][0];
                int b = testCases[i][1];
                int result = addNumbers(a, b);
                System.out.println("Test Case " + (i + 1) + ": " + a + " + " + b + " = " + result);
            }
        }
}
