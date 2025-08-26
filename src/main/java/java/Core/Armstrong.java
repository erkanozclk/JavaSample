package java.Core;

public class Armstrong {


    /**
     * java.Core.Armstrong Number:**
     * A number that is equal to the sum of its own digits each raised to the power
     * of the number of digits.
     *
     * Example:
     * 153 is java.Core.Armstrong because $1^3 + 5^3 + 3^3 = 153$.
     *
     * */

    // Method to check if a number is java.Core.Armstrong
    public static boolean isArmstrong(int number) {
        int originalNumber = number;
        int sum = 0;
        int digits = String.valueOf(number).length();

        while (number > 0) {
            int digit = number % 10;
            sum += Math.pow(digit, digits);
            number /= 10;
        }

        return sum == originalNumber;
    }


    public static void main(String[] args) {
        int number = 1503;

        if (isArmstrong(number)) {
            System.out.println(number + " is an java.Core.Armstrong number.");
        } else {
            System.out.println(number + " is NOT an java.Core.Armstrong number.");
        }
    }


}
