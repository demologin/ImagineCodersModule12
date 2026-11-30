package com.javarush.lesson06;

import java.util.Arrays;
import java.util.Scanner;

public class SalaryTable {
    public static void main(String[] args) {
        //input data
        String input = """
                3
                Ivanov Petrov Elon
                2000 3000 100500
                """;
        Scanner scanner = new Scanner(input);
        int count = scanner.nextInt();
        String[] names = new String[count];
        int[] salary = new int[count];
        for (int i = 0; i < names.length; i++) {
            names[i] = scanner.next();
        }
        for (int i = 0; i < salary.length; i++) {
            salary[i] = scanner.nextInt();
        }
        //output data
        String titleTable = "| # |     Name    | Salary  |";
        String line = "=".repeat(titleTable.length());
        System.out.println(line);
        System.out.println(titleTable);
        System.out.println(line);
        int counter = 1;
        for (int i = 0; i < names.length; i++) {
            String rowFormat = "|%2d.|%13s|$%-8d|\n";
            System.out.printf(rowFormat, counter++, names[i], salary[i]);
        }
        System.out.println(line);

    }
}
