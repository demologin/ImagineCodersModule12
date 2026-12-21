package com.javarush.lesson13;

import java.util.Arrays;

public class Runner {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(args));
        System.out.println("E=" + Math.PI);

        App[] apps = new App[32];
        for (int i = 0; i < 32; i++) {
            apps[i] = new App("app #" + i);
            App.InnerButton button = apps[i].new InnerButton("button #" + i);
        }
        System.out.println(apps[apps.length-1].getTitle());
        System.out.println("app count=" + App.getCounter());
    }
}
