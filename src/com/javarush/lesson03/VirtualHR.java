package com.javarush.lesson03;

import java.util.Scanner;

public class VirtualHR {

    public static final int MIN_AGE_JUNIOR = 18;
    public static final int MAX_AGE_JUNIOR = 25;
    public static final int MIN_SALARY_JUNIOR = 400;
    public static final int MAX_SALARY_JUNIOR = 1000;
    public static final int MIN_EXP_JUNIOR = 0;

    public static final int MIN_AGE_SENIOR = 26;
    public static final int MAX_AGE_SENIOR = 60;
    public static final int MIN_SALARY_SENIOR = 2500;
    public static final int MAX_SALARY_SENIOR = 5000;
    public static final int MIN_EXP_SENIOR = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Начинаем собеседование");
        System.out.print("Укажите возраст:");
        int age = scanner.nextInt();
        System.out.print("Укажите желаемую з.п.:");
        int salary = scanner.nextInt();
        System.out.print("Сколько лет опыта:");
        int exp = scanner.nextInt();
        boolean isJunior = age >= MIN_AGE_JUNIOR && age <= MAX_AGE_JUNIOR
                           && salary >= MIN_SALARY_JUNIOR && salary <= MAX_SALARY_JUNIOR
                           && exp == MIN_EXP_JUNIOR;
        boolean isSenior = age >= MIN_AGE_SENIOR && age <= MAX_AGE_SENIOR
                           && salary >= MIN_SALARY_SENIOR && salary <= MAX_SALARY_SENIOR
                           && exp >= MIN_EXP_SENIOR;
        if (isJunior || isSenior) {
            System.out.println("Предлагаем офер!");
            String message = isJunior ? "Предлагаем позицию джуна" : "Предлагаем позицию сеньора";
            System.out.println(message);
        } else {
            System.out.println("Мы вам перезвоним!");
        }
    }
}
