package java.Core.arrays;

import java.util.Arrays;

public class First2MaxNumInAnArray {


    // Method 1: Sorting
    public static int[] findTwoMaxBySorting(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return new int[]{copy[copy.length - 1], copy[copy.length - 2]};
    }

    // Method 2: Single pass loop (efficient)
    public static int[] findTwoMaxByLoop(int[] arr) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2 && num != max1) {
                max2 = num;
            }
        }
        return new int[]{max1, max2};
    }


    public static void max2Array(int[] arr){

        ///method 1 sorting

//        Arrays.sort(arr);
//
//        System.out.println("The biggest num is :     " + arr[arr.length-1] +"   "+ arr[arr.length-3]);

        /// Method 2 loop

//        TreeSet<Integer> set = new TreeSet<>();
//
//        for(int each : arr){
//            set.add(each);
//        }

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int i=0; i <arr.length; i++){

            if (max1 <arr[i]){
                max2=max1;
                max1=arr[i];
            }
           else if(arr[i]>max2 && max1!=arr[i]){
                max2 = arr[i];
            }
        }

        System.out.println(max1 + "     ,,,,    "+ max2);







    }






    // Main method to test
    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 89, 99, 34, 99, 23};

        max2Array(numbers);
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();





        System.out.println("Array: " + Arrays.toString(numbers));

        System.out.println("Two Max (Sorting): " + Arrays.toString(findTwoMaxBySorting(numbers)));
        System.out.println("Two Max (Loop):    " + Arrays.toString(findTwoMaxByLoop(numbers)));

    }
}

/**
 * ### **How each works:**
 * <p>
 * Method 1 (Sorting):** Copies array, sorts ascending, picks last two elements.
 * Method 2 (Loop):** Tracks two largest values in one pass — **fastest** for large arrays.
 * Method 3 (Streams):** Uses Java 8+ streams, removes duplicates, sorts in descending order, takes top 2.
 */




