package com.generics;

import java.util.ArrayList;
import java.util.List;

public class GenericsMethodCombineStringAndInteger {
    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>();
        list1.add("Barn");
        list1.add("Odom");

        List<Integer> list2 = new ArrayList<>();
        list2.add(81);
        list2.add(33);

        List<String> result = combine(list1,list2);
        System.out.println(result);
    }

    public static List<String> combine(List<String> stringList, List<Integer> integerList) {
        List<String> combined = new ArrayList<>();
        combined.addAll(stringList);
        for(Integer num : integerList) {
            combined.add(String.valueOf(num));
        }
        return combined;
    }
}
