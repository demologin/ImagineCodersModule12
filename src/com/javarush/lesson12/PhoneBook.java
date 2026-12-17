package com.javarush.lesson12;

import java.util.Arrays;

public class PhoneBook {

    private final static int SIZE = 2;

    private final PhoneNumber[][] phoneNumbers = new PhoneNumber[SIZE][0];

    public boolean add(PhoneNumber phoneNumber) {
        int position = getPosition(phoneNumber);
        if (!contains(phoneNumber)) {
            phoneNumbers[position]=Arrays.copyOf(phoneNumbers[position],phoneNumbers[position].length+ 1);
            phoneNumbers[position][phoneNumbers[position].length-1] = phoneNumber;
            return true;
        }
        return false;
    }

    public  boolean contains(PhoneNumber phoneNumber) {
        int position = getPosition(phoneNumber);
        for (PhoneNumber number : phoneNumbers[position]) {
            if (number.equals(phoneNumber)) {
                return true;
            }
        }
        return false;
    }

    private static int getPosition(PhoneNumber phoneNumber) {
        return Math.abs(phoneNumber.hashCode() % SIZE);
    }
}
