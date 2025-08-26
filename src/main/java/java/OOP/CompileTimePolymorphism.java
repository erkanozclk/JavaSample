package java.OOP;

public class CompileTimePolymorphism {


    // Method with 2 int parameters
    public int add(int a, int b) {
        return a + b;
    }

    // Overloaded method with 3 int parameters
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Overloaded method with double parameters
    public double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        CompileTimePolymorphism obj = new CompileTimePolymorphism();

        System.out.println(obj.add(5, 10));           // Calls add(int, int)
        System.out.println(obj.add(5, 10, 15));       // Calls add(int, int, int)
        System.out.println(obj.add(5.5, 10.5));       // Calls add(double, double)
    }


    /***
     *What is Compile-Time Polymorphism?
     * Also called Static Polymorphism or Method Overloading.
     *
     * The method to be called is determined at compile time based on the method signature (method name + parameter types).
     *
     * It allows multiple methods in the same class with the same name but different parameters (different number, type, or order).
     *
     * Improves code readability by using the same method name for similar actions with different inputs.
     *
     * How to achieve it?
     * Define multiple methods in the same class with the same name but different parameter lists.
     *
     * The compiler decides which method to call based on the arguments used.
     *
     * Key points:
     * Method name is same (add), but parameter lists differ.
     *
     * Compiler determines which add method to invoke at compile time.
     *
     * This is compile-time polymorphism because the decision is made before running the program.
     *
     * **/


    /**
     *Simple Summary:
     * Compile-Time Polymorphism is like having multiple tools with the same name but used for
     * different jobs depending on the input — chosen before the program runs.
     *
     * Runtime Polymorphism means the program decides which version of a method to run
     * while it’s running, based on the actual object type.
     * */

}

// Compile-time polymorphism (method overloading)
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

