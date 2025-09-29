package com.pluralsight;

import java.util.Scanner;

public class BasicCalculator {

    public static void main(String args[]){
        Scanner console = new Scanner(System.in);
        System.out.println("Enter 2 Numbers:");
        System.out.println("Number 1: ");
        int x = console.nextInt();
        System.out.println("Number 2: ");
        int y = console.nextInt();
        System.out.println("Enter a Option: ");
        System.out.println("(1) Addition (2) Subtraction" +
                "(3) Multiplication (4) Division");
        int choice = console.nextInt();
        if(choice == 1){
            System.out.println(x + y);
        }
        else if(choice == 2){
            System.out.println(x - y);
        }
        else if(choice == 3){
            System.out.println(x * y);
        }
        else if(choice == 4){
            System.out.println(x / y);
        }
    }
}
