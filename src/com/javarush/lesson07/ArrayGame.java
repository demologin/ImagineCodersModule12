package com.javarush.lesson07;

public class ArrayGame {
    public static void main(String[] args) {
        int[][] gameMap = new int[10][5];
        for (int x = 0; x < gameMap[0].length; x++) {
            gameMap[0][x] = x;
        }
        for (int i = 0, gameMapLength = gameMap.length; i < gameMapLength; i++) {
            for (int j = 0; j < gameMap[i].length; j++) {
                int value = gameMap[i][j];
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
