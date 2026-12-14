package com.javarush.lesson11;

public abstract class Component {

    private int x;
    private int y;

    public Component(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = Math.max(x, 0);
    }

    public abstract void showTextState();

    @Override
    public String toString() {
        return "Component{" +
               "x=" + x +
               ", y=" + y +
               '}';
    }
}
