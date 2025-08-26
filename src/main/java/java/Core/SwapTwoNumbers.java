package java.Core;

public class SwapTwoNumbers {


    // 1. Swap using temp variable
    public static void swapWithTemp(int a, int b) {
        System.out.println("Before Swap (with temp): a=" + a + ", b=" + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("After Swap (with temp):  a=" + a + ", b=" + b);
    }

    // Method 2: Addition/Subtraction Swap (without temp)
    // 2. Swap using addition & subtraction
    public static void swapWithMath(int a, int b) {
        System.out.println("Before Swap (math): a=" + a + ", b=" + b);
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After Swap (math):  a=" + a + ", b=" + b);
    }


    public static void swapp(int a, int b){

//        int temp = a;
//        a=b;
//        b=temp;


        a = a+b; ///a 1+5 =6
        b = a-b; ///b 6-5 =1
        a = a-b; ///a 6-1 =5




        System.out.println("Swapppiiiiinnnngggg :::::::::    " + a +"---------" +b);
    }





    // Main method to test all swap methods
    public static void main(String[] args) {

        swapp(1,5 );


        System.out.println("=== Swap Methods Demo ===");

        swapWithTemp(5, 10);
        System.out.println();


        swapWithMath(5, 10);
        System.out.println();

    }


}
