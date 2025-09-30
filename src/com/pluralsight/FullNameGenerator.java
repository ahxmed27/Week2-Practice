package com.pluralsight;

import java.util.Scanner;

public class FullNameGenerator {

    public static void main(String args[]) {

        System.out.println(nameGenerator());

    }
    public static String nameGenerator() {
        Scanner console = new Scanner(System.in);
        System.out.println("Enter First name: ");
        String first = console.nextLine();
        System.out.println("Enter Middle name: ");
        String middle= console.nextLine();
        System.out.println("Enter Last name: ");
        String last = console.nextLine();
        System.out.println("Suffix: ");
        String suffix = console.nextLine();
        return "Full name: " + first.trim() + " " + (!middle.equals("") ? (middle.trim() + ". " ): "")
                + last.trim() + (suffix != null ? suffix.trim(): "");
    }
}
