package com.javarush.lesson09;

public class DoubleDemo {
    public static void main(String[] args) {
        double[] doubles = {
                0.0, Double.MIN_VALUE,1/16.0,1,16,1023,1024,
                Double.MAX_VALUE,Double.POSITIVE_INFINITY,
                -0.0, -1*Double.MIN_VALUE,-1/16.0,-1,-16,-1023,-1024,
                -1*Double.MAX_VALUE,Double.NEGATIVE_INFINITY,
        };
        for (double value : doubles) {
            long longBits = Double.doubleToLongBits(value);
            String bin = Long.toBinaryString(longBits);
            bin = "%64s".formatted(bin);
            bin = bin.replace(" ", "0");
            System.out.println(bin+" value="+value);
        }
    }
}
