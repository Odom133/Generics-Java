package com.generics;

import java.util.List;

public class GenericsWildCard {

    // ** Can
    /*
        - parameter
        - field
        - local variable
        - return type
     */
    // ** Can not
    /*
        - invoking a generics method
        - instantiating a generics class
     */
    public static void main(String[] args) {
        List<String> list = List.of("Odom", "Pong");
        display(list);
    }

    public static void display(List<?> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}

