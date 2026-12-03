package com.javarush.lesson07;

import java.util.Arrays;
import java.util.Scanner;

public class SalaryQuart {

    public static final int COUNT_PERIODS = 4;

    public static void main(String[] args) {
        String input = """
                3
                Ivanov Petrov Sidorov
                1 2 3 4
                5 6 7 8
                9 10 11 12
                """;
        Scanner scanner = new Scanner(input);
        int count = getCount(scanner);
        String[] devs = getDevs(count, scanner);
        int[][] salaries = getSalaries(count, scanner);
        printTableSalaries(devs, salaries, count);
    }

    private static int getCount(Scanner scanner) {
        System.out.print("Input dev counts: ");
        return scanner.nextInt();
    }

    private static String[] getDevs(int count, Scanner scanner) {
        String[] devs = new String[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Input lastname dev #" + (i + 1) + ": ");
            devs[i] = scanner.next();
        }
        return devs;
    }

    private static int[][] getSalaries(int count, Scanner scanner) {
        int[][] salaries = new int[count][COUNT_PERIODS];
        for (int i = 0; i < salaries.length; i++) {
            System.out.print("Input salaries for dev #" + (i + 1) + ": ");
            for (int j = 0; j < salaries[i].length; j++) {
                salaries[i][j] = scanner.nextInt();
            }
        }
        return salaries;
    }

    private static void printTableSalaries(String[] devs, int[][] salaries, int count) {
        String title = "   Name      Quart#1   Quart#2   Quart#3   Quart#4    Sum";
        String line = "=".repeat(title.length());
        System.out.println();
        System.out.println(line);
        System.out.println(title);
        System.out.println(line);
        double total = 0;
        for (int i = 0; i < devs.length; i++) {
            System.out.printf("%9s: ", devs[i]);
            int sum = 0;
            for (int j = 0; j < salaries[i].length; j++) {
                System.out.printf("%8d ", salaries[i][j]);
                sum += salaries[i][j];
            }
            total += sum;
            System.out.printf("%9d ", sum);
            System.out.println();
        }
        System.out.println(line);
        System.out.printf("Average salary per quart: %.2f%n", total / count / COUNT_PERIODS);
        System.out.println(line);
    }
}
