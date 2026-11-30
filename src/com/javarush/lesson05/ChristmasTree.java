package com.javarush.lesson05;

public class ChristmasTree {
    public static void main(String[] args) {
        /*
        ...*...
        ..***..
        .*****.
        *******
         */

        int HEIGHT = 4;

       for (int row = 1; row <= HEIGHT; row++) {
           int left = HEIGHT - (row - 1);
           int right = HEIGHT + (row - 1);
           for (int col = 1; col <= 2 * (HEIGHT - 1) + 1; col++) {
               boolean isTree = left <= col && right >= col;
               System.out.print(isTree ? "*" : ".");
           }
           System.out.println();
       }
    }
}
