package com.example.utils;

public class TranStrUtils {
    public static String upperFirstLetter(String str) {
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }
}
