package com.javarush.lesson09;

public class SystemCypher {

    public static final String TITLE = "DEC OCT HEX BIN";

    public static void main(String[] args) {
        int[] cyphers = {
                0, 1, 2, 0b11, 4, 5, 6, 07, 010,
                9, 10, 11, 0xc, 13, 14, 0xf,
        };
        String line = "=".repeat(TITLE.length());
        System.out.println(line);
        System.out.println(TITLE);
        System.out.println(line);

        for (int value : cyphers) {
            String bin = Integer.toBinaryString(value);
            bin = "%4s".formatted(bin);
            bin = bin.replace(" ", "0");
            System.out.printf("%3d %3o %3x %s %n"
                    ,value,value,value,bin);
        }
        System.out.println(line);

    }
}
