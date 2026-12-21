package com.javarush.lesson13;

import java.util.UUID;

public class App {

    static {
        System.out.println("before init counter=" + App.counter);
    }

    private static int counter=10;

    static {
        System.out.println("after init counter=" + counter);
    }

    public static int getCounter() {
        return counter;
    }


    static class NestedButton  {}


    //=========================================================
    {
        System.out.println("before init title=" + this.title);
    }

    private String title = "none";

    {
        System.out.println("after init title=" + this.title);
    }

    private UUID uuid;

    public App(String title) {
        this.title = title;
        uuid = UUID.randomUUID();
        counter++;
        System.out.println("constructor complete title=" + this.title);
    }

    public String getTitle() {
        return title;
    }

    class InnerButton {
        public final String name;

        InnerButton(String name) {
            this.name = name;
        }
    }

}


