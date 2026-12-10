package com.javarush.lesson09;

import java.util.Arrays;
import java.util.Scanner;

public class StringPool {
    public static void main(String[] args) {
        String one = "one";
        String two = "two";
        String second = "two";
        String[] cyphers = {one, two, two};
        System.out.println(Arrays.toString(cyphers));

        Scanner scanner = new Scanner("one two three");
        String oneScan = scanner.next();
        String twoScan = scanner.next().intern();
        System.out.println(one==oneScan);
        System.out.println(two.equals(twoScan));
    }
}
