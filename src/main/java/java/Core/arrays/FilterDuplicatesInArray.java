package java.Core.arrays;

import java.util.*;

public class FilterDuplicatesInArray {


    // Method 1: Using LinkedHashSet (keeps order)
    public static int[] removeDuplicatesUsingSet(int[] arr) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        return set.stream().mapToInt(Integer::intValue).toArray();
    }

    // Method 2: Using Streams distinct()
    public static int[] removeDuplicatesUsingStream(int[] arr) {
        int[] dub = Arrays.stream(arr).distinct().toArray();
        return dub;
    }

    // Method 3: Manual loop check
    public static int[] removeDuplicatesUsingLoop(int[] arr) {
        List<Integer> list = new ArrayList<>();
        for (int num : arr) {
            if (!list.contains(num)) {
                list.add(num);
            }
        }

        int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }
        return result;
    }


    public static int[] removeDubs(int[] arr){

        // Method 1 is using set
//        Set<Integer> set = new HashSet<>();
//        for(Integer each:arr){
//            set.add(each);
//        }
//        int[] removed = new int[set.size()];
//        int i =0;
//        for (int each : set){
//            removed[i++]=each;
//        }
//        return removed;

        //Method 2 is using Stream
//        int[] removed = Arrays.stream(arr).distinct().toArray();
//        return removed;

        //Method 3 is using loop(in build) actually list

        List<Integer> list = new ArrayList<>();

        for (int each : arr){
          if(!list.contains(each)){
              list.add(each);
          }
        }

        int[] newArray = new int[list.size()];

        for(int i=0; i<list.size(); i++){
            newArray[i]=list.get(i);
        }

        return newArray;

    }








    // Main method to test
    public static void main(String[] args) {
        int[] numbers = {4, 5, 9, 4, 9, 1, 5, 3, 3, 7};

        System.out.println("Removed duns Array: " +Arrays.toString(removeDubs(numbers)));
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();







        System.out.println("Original Array: " + Arrays.toString(numbers));

        System.out.println("No Duplicates (Set):    " + Arrays.toString(removeDuplicatesUsingSet(numbers)));
        System.out.println("No Duplicates (Stream): " + Arrays.toString(removeDuplicatesUsingStream(numbers)));
        System.out.println("No Duplicates (Loop):   " + Arrays.toString(removeDuplicatesUsingLoop(numbers)));
        //System.out.println("No Duplicates (Loop 2222):   " + Arrays.toString(removeDubs(numbers)));

    }


    //listttt
    public static Set<String> processList(List<String> listContainingDuplicates) {
        final Set<String> resultSet = new HashSet<String>();
        final Set<String> tempSet = new HashSet<String>();
        for (String yourInt : listContainingDuplicates) {
            if (!tempSet.add(yourInt)) {
                resultSet.add(yourInt);
            }
        }
        return resultSet;
    }
}

/**
 * ### **How each method works:**
 * <p>
 * 1. **LinkedHashSet:**
 * * Removes duplicates automatically because sets store unique values.
 * * `LinkedHashSet` keeps insertion order.
 * 2. **Stream distinct():**
 * * Java 8+ one-liner to filter duplicates.
 * 3. **Manual loop:**
 * * Checks each element before adding to a list.
 * * Works without any advanced Java features.
 */


