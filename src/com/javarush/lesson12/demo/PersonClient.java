package com.javarush.lesson12.demo;

public class PersonClient {
    public static void main(String[] args) {
        Person person = new Person("Ivanov", 42, 12345);
        System.out.println(person);
        person.setAge(43);
        System.out.println(person);
        person.setSalary(123456);
        System.out.println(person);
    }
}
