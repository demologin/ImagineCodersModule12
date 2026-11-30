package com.javarush.lesson06;

import java.util.Arrays;

public class DeduplicateStringArray {

    public static void main(String[] args) {
        String[] input = {
                "one", "one", "three", "two", "four", "two",
                "five", "six", "seven", "four", "four", "four",
                "eight", "nine", "ten", "two", "nine", "ten",
        };

        int uniqueCounter = 0;
        for (int i = 0; i < input.length; i++) {
            if (input[i] != null) {
                uniqueCounter++;
                for (int j = i + 1; j < input.length; j++) {
                    if (input[i].equals(input[j])) {
                        input[j] = null;
                    }
                }
            }
        }


        int newLength = uniqueCounter;
        String[] output = new String[newLength];
        int resultIndex = 0;
        for (String s : input) {
            if (s != null) {
                output[resultIndex++] = s;
            }
        }

        for (String s : input) {
            System.out.println(s);
        }
        System.out.println(Arrays.toString(output));
    }
}
