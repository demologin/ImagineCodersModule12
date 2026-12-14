package com.javarush.lesson11;

public class InputBox extends Component {

    private final String value;

    public InputBox(int x, int y, String value) {
        super(x, y);
        this.value = value;
    }
    public InputBox(int x, int y) {
        this(x, y, "none");
    }

    @Override
    public void showTextState() {
        System.out.println("InputBox value: "+value);
    }

    @Override
    public String toString() {
        return "InputBox{" +
               "x=" + this.getX() + ", y=" + this.getY() +
               " value='" + value + '\'' +
               "} " + super.toString();
    }
}
