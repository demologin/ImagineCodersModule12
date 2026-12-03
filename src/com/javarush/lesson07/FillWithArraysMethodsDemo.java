package com.javarush.lesson07;

import java.util.Arrays;

public class FillWithArraysMethodsDemo {
    public static void main(String[] args) {
        int[][] array2D = {
                {1, 2, 3},
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 0},
                {6, 7, 8, 9, 0, 5, 6},
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 9, 9, 9},
                {1, 2, 3, 4, 5, 4, 3, 2}
        };
        int startPosition = 5;
        for (int[] row : array2D) {
            if (startPosition < row.length) {
                Arrays.fill(row, startPosition, row.length, 42);
            }
            startPosition--;
        }

        for (int[] row : array2D) {
            System.out.println(Arrays.toString(row));
        }
    }

}
