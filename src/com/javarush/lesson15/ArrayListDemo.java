package com.javarush.lesson15;

import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {
        Integer[] array = {0, 1, 22, 33, 42, 5, 6, 3, 8, 9};
        List<Integer> integers = new ArrayList<>(Arrays.asList(array));
        integers.add(integers.size(),11);
        Integer preLast = integers.get(integers.size() - 1);
        System.out.println("preLast=" + preLast);
        Integer i = 3;
        integers.remove(i);
        System.out.println(integers);
        integers.remove(Integer.valueOf(42));
        for (Integer integer : integers) {
            System.out.println(integer);
        }
//        for (Iterator<Integer> iterator = integers.iterator(); iterator.hasNext(); ) {
//            Integer element = iterator.next();
//            if (element.equals(42)) {
//                iterator.remove();
//            } else {
//                System.out.println(element);
//            }
//        }
    }
}
