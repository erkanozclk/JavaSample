package java.Core;

public class Factorial {


    // Public method to calculate factorial iteratively
    public static long factorial(int number) {
        long factorialSum = 1;
        for (int i = 1; i <= number; i++) {
            factorialSum *= i;
        }
        return factorialSum;
    }

    public static double factorial2(int number){

        double sum = 1;

      for (int i = 1; i<= number; i++){

          sum *=i ;
      }

        return sum;
    }

    public static void main(String[] args) {
        int number = 10;
        long result = factorial(number);

        System.out.println("java.Core.Factorial of " + number + " is " + result);

        double res = factorial2(number);
        System.out.println("java.Core.Factorial of " + number + " is " + res);
    }

}
