package com.javarush.lesson15;

public class WrapDemo {
    public static void main(String[] args) {
        Integer i = -128;
        Integer j = i+0;
        Integer k = j + j;

        System.out.println("k=" + k);
        System.out.println("i==j -> " + (i == j));
    }
}
