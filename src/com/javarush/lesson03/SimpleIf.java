package com.javarush.lesson03;

import java.util.Scanner;

public class SimpleIf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();
        if (age >= 18) {
            System.out.print("You are 18 years old");
            System.out.println("!");
        } else if (age >= 16) {
            System.out.println("You are 16..18 years old");
        } else if (age >= 0) {
            System.out.println("You are not 16 years old");
        } else {
            System.out.println("You are not born yet");
        }
    }
}
