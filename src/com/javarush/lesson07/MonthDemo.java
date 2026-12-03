package com.javarush.lesson07;

public class MonthDemo {
    public static void main(String[] args) {
        int[][] month = {
                {31, 28, 31},
                {30, 31, 30},
                {31, 31, 30},
                {31, 30, 31}
        };
        for (int i = 0; i < month.length; i++) {
            int quartNumber = i + 1;
            System.out.print("Q" + quartNumber+": ");
            for (int j = 0; j < month[i].length; j++) {
                int daysCountInMonth = month[i][j];
                System.out.print(daysCountInMonth+" ");
            }
            System.out.println();
        }
    }
}
