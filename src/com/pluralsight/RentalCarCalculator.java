package com.pluralsight;

import java.util.Scanner;

public class RentalCarCalculator {
    public static Scanner console = new Scanner(System.in);
    public static void main(String args[]){
        displayMenu();
        calculate(date(), days(), tolltag(), gps(), roadside(), age());

    }

    private static void calculate(String date, int days, boolean tolltag, boolean gps, boolean roadside, int age) {

        double total = days * 29.99;
        total = total + (tolltag ? 3.95: 0) + (gps ? 2.95: 0) + (roadside ? 3.95: 0);
        if(age < 25){
            total = total + (total * .3);
        }
        System.out.println("The car will be ready by: " + date);
        System.out.println("Your total for car rental for " + days + " days is: $" + String.format("%.2f", total));

    }

    private static String date() {
        System.out.println("What date do you want to pick up your car ");
        return console.nextLine();
    }

    private static int age() {
        System.out.println("How old are you: ");
        int x = console.nextInt();
        return x;
    }

    private static boolean roadside() {
        System.out.println("Do you want roadside assistance for ($3.95 a day):");
        String answer = console.next();
        return answer.equalsIgnoreCase("yes");
    }

    private static boolean gps() {
        System.out.println("Do you want roadside gps($2.95 a day):");
        String answer = console.next();
        return answer.equalsIgnoreCase("yes");
    }

    private static boolean tolltag() {
        System.out.println("Do you want toll tag($3.95 a day)");
        String answer = console.next();
        return answer.equalsIgnoreCase("yes");
    }

    private static int days() {
        System.out.println("How many days do you want the car");
        return console.nextInt();

    }

    private static void displayMenu() {
        System.out.println("Welcome to the Rental Car company");

    }
}
