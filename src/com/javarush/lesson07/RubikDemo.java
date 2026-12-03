package com.javarush.lesson07;

import java.util.Arrays;

public class RubikDemo {
    public static void main(String[] args) {
        int[][][] rubik = new int[3][3][3];
        for (int i = 0; i < rubik.length; i++) {
            for (int j = 0; j < rubik[i].length; j++) {
                for (int k = 0; k < rubik[i][j].length; k++) {
                    rubik[i][j][k] = i + j + k;
                }
            }
        }
        print3D(rubik);
    }

    private static void print3D(int[][][] array3D) {
        for (int i = 0, array3DLength = array3D.length; i < array3DLength; i++) {
            int[][] array2D = array3D[i];
            System.out.println("Layer #" + i);
            for (int[] row : array2D) {
                System.out.println(Arrays.toString(row));
            }
            System.out.println("=".repeat(array3DLength * 3));
        }
    }
}
