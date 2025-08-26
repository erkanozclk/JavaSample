package java.Core;

public class Fibonacci {

/**
 * Sure! Here’s a short description for java.Core.Fibonacci:
 *
 * **java.Core.Fibonacci Sequence:**
 * A series of numbers where each number is the sum of the two preceding ones,
 * starting from 0 and 1.
 *
 * Example:
 * 0, 1, 1, 2, 3, 5, 8, 13, ...
 *
 *
 * **/
    // Method to print first n java.Core.Fibonacci numbers
    public static void printFibonacci(int n) {
        int a = 0, b = 1;

        System.out.print("java.Core.Fibonacci series up to " + n + " terms: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");

            int next = a + b;
            a = b;
            b = next;
        }
    }

    public static void fibNumbers(int n){

        int a =0;
        int b =1;

        for (int i=1; i<=n; i++){

            System.out.println(a + " ");
            int fib =  a + b;
            a=b;
            b = fib;

        }

    }


    public static void main(String[] args) {
        int terms = 10;
        printFibonacci(terms);
        fibNumbers(terms);
    }


}
