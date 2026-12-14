package com.javarush.lesson11;

public class Button extends Component {

    private final String hint;

    public Button(int x, int y, String hint) {
        super(x, y);
        this.hint = hint;
    }

    @Override
    public void showTextState() {
        System.out.println("Button hint: " + hint);
    }

    @Override
    public String toString() {
        return "Button{" +
               "x="+this.getX() + ", y=" + this.getY() +
               " hint='" + hint + '\'' +
               "} ";
    }
}
