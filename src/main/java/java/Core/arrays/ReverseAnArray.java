package java.Core.arrays;

import java.util.Arrays;

public class ReverseAnArray {


    public static void main(String[] args){

        String[] arrrr= {"erkan", "ozclk","Hello"};

        System.out.println("Reversed Array is :   "+ Arrays.toString(reverseStringArray(arrrr)));

        String[] words = {"apple", "banana", "cherry", "date"};



        String[] reversedWords = reverseWithoutTemp(words);
        System.out.println("Reversed array: " + Arrays.toString(reversedWords));

    }

    public static String[] reverseStringArray(String[] arr){

        String[] reverse = new String[arr.length];

        for (int i=0; i<=arr.length-1; i++){

            String word = arr[arr.length-1-i];
            String reversedStr = "";
            for(int j=word.length()-1; j>=0; j--){
                reversedStr +=word.charAt(j);
            }

            reverse[i] = reversedStr;

        }

        return reverse;
    }


    public static String[] reverseWithoutTemp(String[] arr){

        int start =0;
        int end = arr.length-1;

        while (start<end){
            String temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;


        }
        return arr;

    }


}
