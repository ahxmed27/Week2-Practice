package com.pluralsight;

import java.util.Scanner;
import java.util.regex.Pattern;

public class HighScoreWins {

    public static void main(String args[]){

        Scanner console = new Scanner(System.in);
        System.out.println("Enter a score in the format Team1: Team2| Score1: Score2: ");
        String input = console.nextLine();
        String [] original = input.split(Pattern.quote("|"));
        String temp = original[0];
        String temp2 = original[1];
        String [] scores = temp2.split(Pattern.quote(":"));
        String [] teams = temp.split(Pattern.quote(":"));
        if(Integer.parseInt(scores[0]) > Integer.parseInt(scores[1])){
            System.out.println("Winner: " + teams[0]);
        }
        else{
            System.out.println("Winner: " + teams[1]);
        }


    }
}
