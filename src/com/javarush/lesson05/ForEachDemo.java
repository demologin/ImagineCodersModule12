package com.javarush.lesson05;

public class ForEachDemo {
    public static void main(String[] args) {
        int[] array={11,22,33,4,5,6,7,8,9,10};
        for (int i : array) {
            System.out.print(i + " ");
        }
    }
}
