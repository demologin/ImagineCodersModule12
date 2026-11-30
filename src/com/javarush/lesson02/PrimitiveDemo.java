package com.javarush.lesson02;


import java.util.Scanner;

public class PrimitiveDemo {
    public static void main(String[] args) {
//        byte byteValue = 127;
//        byte maxValue = Byte.MAX_VALUE;
//        short s = 32767;
//        short maxValueShort = Short.MAX_VALUE;
//        int i = 127;
//        int maxValueInt = Integer.MAX_VALUE;
//        long l = 127;
//        Long maxValueLong = Long.MAX_VALUE;
//        long l1 = 0x1111111L;
//
//        float f = 32767.0F;
//        double d = 32767.0;
//
//        char c = 65;
//        c++;
//        char result = (char) (c - 1);
//        System.out.println(result);
//
//        String message = "Hello world";

        Scanner scanner = new Scanner("5 hello");
        int n = scanner.nextInt();
        String word = scanner.next();
        for (int i = 0; i < n; i++) {
            System.out.println(i + ":" + word);
        }

    }
}
