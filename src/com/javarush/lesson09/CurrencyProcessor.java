package com.javarush.lesson09;

import java.util.Arrays;
import java.util.Scanner;
import java.util.StringJoiner;
import java.util.StringTokenizer;

public class CurrencyProcessor {
    public static void main(String[] args) {
        String input="USD, EUR\nBYR, RUR\n UAH, CHF, BTC, \nYCI \nend";
        Scanner scanner = new Scanner(input);
        StringBuilder stringBuilder = new StringBuilder();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.equals("end")) {
                break;
            }
            stringBuilder
                    .append(line)
                    .append(" ");
        }
        String string = stringBuilder.toString().trim();
        System.out.println(string);

        StringTokenizer tokenizer = new StringTokenizer(string, " ,:;");
        int count = tokenizer.countTokens();
        String[] currencies = new String[count];
        int i = 0;
        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            currencies[i++] = token;
        }

        StringJoiner joiner = new StringJoiner(", ", "{", "}");
        for (String currency : currencies) {
            joiner.add(currency);
        }
        String output = joiner.toString();
        System.out.println(output);
    }
}
