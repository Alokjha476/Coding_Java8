package com.knowledge.interfaces;

public class A implements MyInterfaces{
    public static void main(String[] args) {
        A obj = new A();
        System.out.println( obj.add(2,3));
        obj.add(2,3,4);
        
    }

    @Override
    public int add(int a, int b) {
        return a+b;
    }

    @Override
    public void add(int a, int b, int c) {
        System.out.println(a+b+c);
    }


}
