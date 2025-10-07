package com.generics;

public class GenericsAndInheritance {
    public static void main(String[] args) {
        String str = "ODOM";
        Object obj = new Object();
        obj = str;
        System.out.println(obj);

        Odom<String> sss = new Odom<>();
        Odom<Object> ddd = new Odom<>();

        Pong<Object> ttt = new Pong<>();

        ddd = ttt;
    }

    static class Odom <T>{

    }

    static class Pong<T> extends Odom<T> {

    }
}
