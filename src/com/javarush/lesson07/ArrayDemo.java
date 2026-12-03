package com.javarush.lesson07;

import java.util.Arrays;

public class ArrayDemo {

    public static void main(String[] args) {
        int[][] array = {
                {1, 2, 3, 4}, //0
                {5, 6, 7, 8, 7}, //1
                {7, 8, 9, 0, 8, 9}, //2
        };
        for (int[] row : array) {
            System.out.print("[");
            for (int j = 0; j < row.length; j++) {
                String delimiter = j < row.length - 1 ? ", " : "";
                System.out.print(row[j] + delimiter);
            }
            System.out.println("]");
        }
    }
}
