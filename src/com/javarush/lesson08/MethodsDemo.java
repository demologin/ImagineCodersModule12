package com.javarush.lesson08;

import java.util.Scanner;

public class MethodsDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner("10 -1 8 7 6 5 4 3 2 1 0");
        int[] grades = getIntArray(scanner);
        printArray(grades);
        printArray(grades, '{', '}', ":");
        printArray(grades, '(', ')');

        int medianValue= Statistics.getMedian(grades);
        System.out.println("medianValue=" + medianValue);
        int maxValue= Statistics.getMax(grades);
        System.out.println("maxValue=" + maxValue);
        int minValue= Statistics.getMin(grades);
        System.out.println("minValue=" + minValue);
        double avg= Statistics.getAvg(grades);
        System.out.println("avg=" + avg);
    }


    private static int[] getIntArray(Scanner scanner) {
        System.out.print("Input size:");
        int count = scanner.nextInt();
        int[] grades = new int[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Input grade #" + (i + 1) + ":");
            grades[i] = scanner.nextInt();
        }
       return grades;
    }

    private static void printArray(int[] grades, char leftSymbol, char rightSymbol) {
        printArray(grades, leftSymbol, rightSymbol, ", ");
    }

    private static void printArray(int[] grades) {
        printArray(grades, '[', ']', ", ");
    }

    private static void printArray(int[] array, char leftSymbol, char rightSymbol, String delimiter) {
        System.out.print(leftSymbol);
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            System.out.print(i < array.length - 1 ? delimiter : "");
        }
        System.out.println(rightSymbol);
    }
}
