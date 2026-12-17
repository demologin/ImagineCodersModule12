package com.javarush.lesson12;

import java.util.concurrent.ThreadLocalRandom;

public class PhoneClientDemo {
    public static void main(String[] args) {
        PhoneNumber usaNumber1 = new PhoneNumber("1", "46", 1234567);
        PhoneNumber findNumber = new PhoneNumber("1", "46", 1234567);
        PhoneNumber byNumber = new PhoneNumber("375", "25", 7654321);
        PhoneNumber ruNumber = new PhoneNumber("7", "904", 1234567);

        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add(usaNumber1);
        phoneBook.add(usaNumber1);
        phoneBook.add(usaNumber1);
        phoneBook.add(usaNumber1);
        phoneBook.add(byNumber);
        phoneBook.add(ruNumber);

        for (int i = 0; i < 100000; i++) {
            phoneBook.add(new PhoneNumber("1","1", ThreadLocalRandom.current().nextInt()));
        }
        if (phoneBook.contains(findNumber)) {
            System.out.println(findNumber+" exists");
        } else {
            System.out.println(findNumber+" does not exist");
        }
    }
}
