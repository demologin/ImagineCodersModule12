package com.javarush.lesson07;

public class IncorrectSize {
    public static void main(String[] args) {
        int[][] array2D = new int[3][];
        array2D[0] = new int[]{1, 2, 3, 4, 5, 6};
        array2D[1] = new int[]{1, 2, 3};
        array2D[2] = new int[]{1, 3, 7, 9};
        for (int i = 0; i < array2D.length; i++) {
            for (int j = 0; j < array2D[i].length; j++) {
                System.out.print(array2D[i][j] + " ");
            }
            System.out.println();
        }
    }
}
