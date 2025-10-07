package com.generics;

import java.util.ArrayList;
import java.util.List;

public class GenericsMethod {
    public static <T> boolean isEqual(GenericsType<T> t1, GenericsType<T> t2) {
        return t1.getValue().equals(t2.getValue());
    }

    public static <T> List<T> combine(List<T> list1, List<T> list2) {
        List<T> result = new ArrayList<>();
        result.addAll(list1);
        result.addAll(list2);
        return result;
    }

    public static void main(String[] arg) {

        /*
        GenericsType<Integer> t1 = new GenericsType<>();
        t1.setValue(5);
        GenericsType<Integer> t2 = new GenericsType<>();
        t2.setValue(5);

        boolean test = GenericsMethod.isEqual(t1, t2);
        System.out.println(test);
         */

        List<String> list1 = new ArrayList<>();
        list1.add("Barn");
        list1.add("Odom");

        List<String> list2 = new ArrayList<>();
        list2.add("81");
        list2.add("33");

        List<String> result = combine(list1,list2);
        System.out.println(result);
    }

}
