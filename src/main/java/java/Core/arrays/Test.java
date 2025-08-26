package java.Core.arrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Test {

    public static void main(String[] args) {
        String[] sample = {"Erkan", "ozclk", "rbc", "aaa"};
        System.out.println(Arrays.toString(reversed(sample)));

    }

    //loop
    // new array

    private static String[] reversed(String[] arr){
        String[] reverse = new String[arr.length];

        for (int i=arr.length-1; i>=0; i--){
            reverse[i] = arr[arr.length-1-i];
        }

        return reverse;

    }




}
