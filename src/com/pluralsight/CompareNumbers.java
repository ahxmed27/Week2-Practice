package com.pluralsight;

public class CompareNumbers {

    public static void main(String args[]){
        System.out.println(isNumEven(4));
        System.out.println(isPositive(-5.5));
    }

    private static boolean isPositive(double x) {
        return x > 0;
    }

    private static boolean isNumEven(int i) {
        return i % 2 == 0;
    }
}
