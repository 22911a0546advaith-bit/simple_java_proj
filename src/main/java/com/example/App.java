package com.example;

public class App {

    public static String greet(String name) {
        return "Hello, " + name + "!";
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "World";
        System.out.println(greet(name));
        System.out.println("8 + 8 = " + add(8, 8));
    }
}