package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {

    public static Scanner console = new Scanner(System.in);
    public static void main(String args[]){
        System.out.println("Enter a name in one of the following two formats:\n" +
                "first last (Type 1) or first middle last (Type 2)");
        int x = console.nextInt();
        console.nextLine();
        nameSplitter(x);
        }

    private static void nameSplitter(int data) {
        System.out.println("Please enter your name: ");
        String answer = console.nextLine();
        String [] split = answer.split(" ");
        System.out.println("First name: " + split[0].trim());
        if(data == 1){
            System.out.println("Middle name: (None)");
            System.out.println("Last name: " + split[1].trim());
        }
        else{
            System.out.println("Middle name: " + split[1].trim());
            System.out.println("Last name: " + split[2].trim());
        }
    }

}
