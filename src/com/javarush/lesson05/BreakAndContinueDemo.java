package com.javarush.lesson05;

import java.util.Scanner;

public class BreakAndContinueDemo {
    public static void main(String[] args) {
        String in = """
                1
                2
                3
                4
                5
                incorrect
                100
                end
                """;
        Scanner scanner = new Scanner(in);
        while (true) {
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                if (value % 5 == 0) {
                    System.out.println("Value: " + value + " % 5 == true");
                    continue;
                }
                System.out.println("Value=" + value);
            } else {
                String input = scanner.next();
                System.out.println("Input: " + input);
                if ("end".equals(input)) {
                    System.out.println("END");
                    break;
                }
                System.out.println("Incorrect input, need integer value");
            }
        }
    }
}
