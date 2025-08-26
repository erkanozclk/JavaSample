package java.Core;

public class SumOfDigits {


    // Public method to calculate sum of digits
    public static int sumOfDigits(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number = number / 10;
        }
        return sum;
    }


    public static void main(String[] args) {
        int number = 1346;
        int result = sumOfDigits(number);
        System.out.println("Sum of digits of " + number + " is " + result);
    }


}
