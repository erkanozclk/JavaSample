package java.OOP;

public class DynamicPolymorphism {

    /**
     * What is Dynamic Polymorphism?
     * Dynamic Polymorphism is when a call to an overridden method is resolved at runtime rather than compile time.
     *
     * It is also known as method overriding.
     *
     * This allows Java to decide which method implementation to execute based on the actual object's type that a reference variable points to at runtime.
     *
     * It enables flexible and extensible code — you can write code that works with a superclass reference but runs the subclass's specific method version.
     ///////////////
     * How to achieve it?
     * Use inheritance and method overriding.
     *
     * Parent class declares a method.
     *
     * Child class overrides the method with its own implementation.
     *
     * Use a parent class reference to point to a child class object.
     *
     * When the method is called on this reference, the child’s overridden method runs.
     *
     //////////
     Key points:
     animal is a reference of type Animal.
     At runtime, the actual object's method (Dog or Cat) is called.
     This is dynamic dispatch, deciding method implementation during runtime,
     hence dynamic polymorphism.
     *
     * **/

    public static void main(String[] args) {
        Animal animal;

        animal = new Dog();
        animal.sound();  // Output: Dog barks

        animal = new Cat();
        animal.sound();  // Output: Cat meows

        animal = new Animal();
        animal.sound();  // Output: Animal makes a sound
    }
}

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}