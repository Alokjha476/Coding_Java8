package com.knowledge.Top_Coding_Questions;

interface Car {
    default void drive() {
        System.out.println("Driving a vehicle");
    }

}

interface Vehicle {
    default void drive() {
        System.out.println( "Driving vehicle");
    }
}

public class A implements Car, Vehicle {
    @Override
    public void drive() {
        System.out.println("Driving a car");
    }

    public static void main(String[] args) {
        A a = new A();
        a.drive();

    }


}


