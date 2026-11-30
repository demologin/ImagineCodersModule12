package com.javarush.lesson05;

public class MulTable {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                System.out.printf("%1d*%1d=%-2d ", i, j, j * i);
            }
            System.out.println();
        }
    }
}
