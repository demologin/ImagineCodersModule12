package com.javarush.lesson11;

public class Client {
    public static void main(String[] args) {
        Component component1 = new Button(100,200,"Click Me");
        InputBox component2 = new InputBox(123,300,"Input value here");
        Component component3 = new InputBox(123,300);
        Component[] components={
                component1,
                component2,
                component3
        };
        for (Component component : components) {
            System.out.println("before change x "+component);
            component.setX(42);
            System.out.println("after change x "+component);
            component.showTextState();
        }
    }
}
