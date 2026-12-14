package com.javarush.lesson11;


public class Primitives {
    public static void main(String[] args) {
        short a = (short) Integer.MAX_VALUE;
        System.out.println(a);
        int maxValue = Integer.MAX_VALUE;
        int maxLong = (int) (maxValue + 1L);
        System.out.println(maxLong);

        Long maxValueLong = Long.MAX_VALUE;
        int i = Long.hashCode(maxValueLong);
    }
}
