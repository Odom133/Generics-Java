package com.generics;

public class GenericsType<T> {
    private T value;

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public static void main(String[] args) {
        GenericsType<String> type = new GenericsType<>();
        type.setValue("Odom");
        String st = type.getValue();
        System.out.println(st);
    }
}
