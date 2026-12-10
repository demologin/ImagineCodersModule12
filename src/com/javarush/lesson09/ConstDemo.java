package com.javarush.lesson09;

import java.util.Arrays;

public class ConstDemo {

    public static final String HELLO_WORLD = "key-hello-world";
    public static final String[] cyphers = {"one", "two", "three", "four", "five", "six", "seven",};

    public static void main(String[] args) {
        System.out.println(HELLO_WORLD);
        cyphers[0] = "\"один\"";
        System.out.println(Arrays.toString(cyphers));
        ConstDemo constDemo = new ConstDemo();
        String helloWorld = ConstDemo.HELLO_WORLD;
    }

    public int count = 0;
    public int sum = 0;

    public void add(int data) {
        sum = sum + data;
        int sum = data * 2;
        count++;
    }
}
