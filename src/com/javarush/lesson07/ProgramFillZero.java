package com.javarush.lesson07;

import java.util.Arrays;

public class ProgramFillZero {
    public static void main(String[] args) {
        int[][] array2D = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 0},
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 0},
                {1, 2, 3, 4, 5}
        };
        for (int i = 0; i < array2D.length; i++) {
            for (int j = 0; j < array2D[i].length; j++) {
                if ((i + j) % 2 == 0) {
                    array2D[i][j] = 0;
                }
            }
        }

        for (int[] row : array2D) {
            System.out.println(Arrays.toString(row));
        }
    }
}
