package java.Core.arrays;

import java.util.Arrays;

public class LargestNumberInArray {


    // Method 1: Sort the array and take the last element
    public static int findLargestBySorting(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length); // avoid modifying original
        Arrays.sort(copy);
        return copy[copy.length - 1];
    }

    // Method 2: Stream API max()
    public static int findLargestByStream(int[] arr) {
        return Arrays.stream(arr).max().getAsInt();
    }

    // Method 3: Loop through and track max manually
    public static int findLargestByLoop(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }









    // Method 4: Using Collections.max() with boxed Integers
    public static int findLargestByCollections(int[] arr) {
        return java.util.Collections.max(
                Arrays.asList(Arrays.stream(arr).boxed().toArray(Integer[]::new))
        );
    }

    // Main method to test all approaches
    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 89, 34, 99, 23};

        System.out.println("Array: " + Arrays.toString(numbers));

        System.out.println("Largest (Sorting):      " + findLargestBySorting(numbers));
        System.out.println("Largest (Stream API):   " + findLargestByStream(numbers));
        System.out.println("Largest (Loop):         " + findLargestByLoop(numbers));
        System.out.println("Largest (Collections):  " + findLargestByCollections(numbers));


    }
}


/***
 *    ### **How it works:**
 *
 * * **Method 1:** Makes a copy of the array, sorts it, and takes the last element.
 * * **Method 2:** Uses Java 8+ `Arrays.stream().max()` for a clean one-liner.
 * * **Method 3:** Classic manual loop, fastest for large datasets without sorting.
 * * **Method 4:** Uses `Collections.max()` after boxing primitive `int` to `Integer`.
 *
 *
 */




