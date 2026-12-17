package com.javarush.lesson12;

import java.util.Objects;

public class PhoneNumber {

    private String countryCode;
    private String opCode;
    private int number;

    public PhoneNumber(String countryCode, String opCode, int number) {
        this.countryCode = countryCode;
        this.opCode = opCode;
        this.number = number;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getOpCode() {
        return opCode;
    }

    public void setOpCode(String opCode) {
        this.opCode = opCode;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        PhoneNumber that = (PhoneNumber) o;
        return getNumber() == that.getNumber()
               && Objects.equals(getCountryCode(), that.getCountryCode())
               && Objects.equals(getOpCode(), that.getOpCode());
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(getCountryCode());
        result = 31 * result + Objects.hashCode(getOpCode());
        result = 31 * result + getNumber();
        return result;
    }

    @Override
    public String toString() {
        return "PhoneNumber{" +
               "countryCode='" + countryCode + '\'' +
               ", opCode='" + opCode + '\'' +
               ", number=" + number +
               '}';
    }
}
