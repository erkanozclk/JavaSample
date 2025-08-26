package java.Core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReverseString {

    public static void main(String[] args) {


        ReverseString example = new ReverseString();
        String word = "hello";

        //Loop
        example.reverseStringLoop(word);

        //String builder
        example.reverseString(word);

        // Char
        char[] letters = word.toCharArray();
        int size = letters.length;

        System.out.print("Original: " + word + "\nReversed: ");
        example.printReverse(letters, size);

        // Collection
        String reversed = reverseStringUsingArrayList(word);
        System.out.println("reversed: " + reversed);
    }

    public String reverseStringLoop(String str) {
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse += str.charAt(i);
        }
        return reverse;
    }


    public String reverseString(String str) {
        return new StringBuilder(str).reverse().toString();
    }


    // Method to print the char array in reverse
    public void printReverse(char[] letters, int size) {
        for (int i = size - 1; i >= 0; i--) {
            System.out.print(letters[i]);
        }
        System.out.println(); // Move to next line after printing
    }

    public static String reverseStringUsingArrayList(String input) {
        List<Character> arrList = new ArrayList<>();
        for (char c : input.toCharArray()) {
            arrList.add(c);
        }

        Collections.reverse(arrList);

        String reverse = "";
        for (char c : arrList) {
            reverse += c;
        }

        return reverse;
    }












}
