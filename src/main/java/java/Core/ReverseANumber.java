package java.Core;

public class ReverseANumber {


    // Method 1: Using while loop and modulus
    public static int reverseUsingLoop(int num) {
        int reversed = 0;
        while (num != 0) {
            int digit = num % 10;   // get last digit
            reversed = reversed * 10 + digit; // append digit
            num /= 10; // remove last digit
        }
        return reversed;
    }

    // Method 2: Using StringBuilder
    public static int reverseUsingStringBuilder(int num) {
        StringBuilder sb = new StringBuilder(String.valueOf(num));
        sb.reverse();
        return Integer.parseInt(sb.toString());
    }


    // Method 4: Using character array manually
    public static int reverseUsingCharArray(int num) {
        char[] arr = String.valueOf(num).toCharArray();
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        return Integer.parseInt(new String(arr));
    }




    public static int reversedNum(int num){

         ///Method 1  String builder

//        String number = String.valueOf(num);
//        StringBuilder str = new StringBuilder(number);
//        String reversed = str.reverse().toString();
//
//        return Integer.parseInt(reversed);
        int reversed =0;
        while (num>0){

            reversed = num % 10;
            num = num/10;

        }

        return reversed;
    }







    // Main method to test all approaches
    public static void main(String[] args) {
        int number = 12345;

        System.out.println("Revesedddddd   :::::     " + reversedNum(number));





        System.out.println("Original number: " + number);
        System.out.println("Reversed (Loop):         " + reverseUsingLoop(number));
        System.out.println("Reversed (StringBuilder):" + reverseUsingStringBuilder(number));
      //  System.out.println("Reversed (Recursion):    " + reverseUsingRecursion(number));
        System.out.println("Reversed (Char Array):   " + reverseUsingCharArray(number));
    }
}


/**
 * ### **Explanation of methods:**
 * <p>
 * 1. **Loop + Modulus:**
 * * Most common method.
 * * Repeatedly extracts the last digit with `% 10` and builds the reversed number.
 * 2. **StringBuilder reverse():**
 * * Easiest way using built-in functions.
 * * Convert to string, reverse, then parse back to integer.
 * 3. **Recursion:**
 * * Demonstrates recursive thinking by passing reversed value along each call.
 * 4. **Character array swap:**
 * * Manual reversal of a char array for more control over operations.
 */



