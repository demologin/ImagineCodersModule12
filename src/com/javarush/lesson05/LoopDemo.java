package com.javarush.lesson05;

import java.util.Scanner;

public class LoopDemo {
    public static void main(String[] args) {
        int n = -5;
        while (n >= 1) {
            System.out.println("While Loop #" + n);
            n--;
        }
        System.out.println("Final value n=" + n);

        int counter = 1;
        for (int m = 50; m >= 10; m--) {
            System.out.println("\"For\" Loop #" + m + " #" + counter);
            counter++;
        }

        int k = 0;
        do {
            System.out.println("Do while Loop #" + k);
            k++;
        } while (k < 10);
        System.out.println("K=" + k);

        String input = "";
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("What do you want to do?");
            input = scanner.nextLine();
        } while (!input.equals("end"));
    }

}
