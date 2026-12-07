package com.javarush.lesson08;

import java.util.Arrays;

public class Statistics {
    public static int getMax(int[] array) {
        int max = Integer.MIN_VALUE;
        for (int element : array) {
            if (element > max) {
                max = element;
            }
        }
        return max;
    }

    public static int getMin(int[] array) {
        int min = Integer.MAX_VALUE;
        for (int element : array) {
            if (element < min) {
                min = element;
            }
        }
        return min;
    }

    public static double getAvg(int[] array) {
        double sum=0;
        for (int element : array) {
            sum += element;
        }
        return sum/array.length;
    }

    public static int getMedian(int[] array) {
        array=array.clone();
        Arrays.sort(array);
        return array[array.length/2];
    }
}
