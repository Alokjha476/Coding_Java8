package com.knowledge.functionalinteface;

@FunctionalInterface
interface Animal {
    void sound();

    static void say() {
        System.out.println("Animal is speaking");
    }

    default void print() {
        System.out.println("I am an animal");
    }

}

interface Animal1 extends Animal {

}

public class Dog implements Animal, Animal1 {
    public static void main(String[] args) {


    }


    @Override
    public void sound() {

    }

    @Override
    public void print() {
        // diamond problem
        //Animal.super.print();
    }
}
