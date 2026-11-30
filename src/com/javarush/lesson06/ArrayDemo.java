package com.javarush.lesson06;

import java.util.Arrays;

public class ArrayDemo {
    public static void main(String[] args) {
        byte[] bytes = {
                1, 2, 3, 4, 5,
                6, 7, 8, 9, 10,
                11, 12, 13, 14, 15,
        };
        System.out.println("bytes.len=" + bytes.length);
        for (int i = bytes.length - 1; i >= 0; i--) {
            String delimiter = i > 0 ? ", " : " ";
            System.out.print(bytes[i] + delimiter);
        }
        System.out.println();

        int[] array = new int[10];
        array[3] = 10;
        for (int intElement : array) {
            System.out.print(intElement + " ");
        }
        System.out.println();

        String[] developers = new String[]{
                "Ivanov",
                "Petrov",
                "Sidorov",
        };
        System.out.println("developers.len=" + developers.length);
        System.out.println(Arrays.toString(developers));

        double[] doubleArray = new double[16];
        for (int i = 0; i < doubleArray.length; i++) {
            doubleArray[i] = i/10.0;
        }
        System.out.println("doubleArray.len=" + doubleArray.length);
        System.out.println(Arrays.toString(doubleArray));
    }
}
