package com.pluralsight;

public class Foramat {

    public static void main(String args[]){
        System.out.println(formatName("Mohamed", "Ali"));
    }

    private static String formatName(String first, String last) {
        return last + ", " + first;
    }
}
