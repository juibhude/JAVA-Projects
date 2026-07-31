/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.api;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args){
            Scanner scanner=new Scanner(System.in);
            Random random=new Random();
            
            //game settings
            int totalRoundsWon=0;
            int minRange=1;
            int maxRange=100;
            int maxAttempts=7; //Rule5:Limit the number of attempts
            boolean playAgain=true;
        {  
           System.out.println(  " Welcome to the Number Game!!!"  );  
            
            //Step6:Loop for multiple rounds
            while(playAgain){
            //Step1:Generate random number within specified range 
            int targetNumber=random.nextInt((maxRange-minRange)+1)+minRange;
            int attemptsTaken=0;
            boolean hasGuessedCorrectly =false;
            
            System.out.println("\n --- New Round ---");
            System.out.println("I have picked a number between " +minRange +"and" +maxRange +".");
            System.out.println("You have "+ maxAttempts +"attempts to guess it.");
            
            //step2,3,4:Prompt,compare, and repeat within attempts limit 
            while(attemptsTaken < maxAttempts && !hasGuessedCorrectly){ 
                System.out.println("Enter your guess:");
                int userGuess=scanner.nextInt();
                attemptsTaken++;
                
                if(userGuess == targetNumber){ 
                    System.out.println("Congratulations! You guessed the correct number in" +attemptsTaken +"attempts.");
                    hasGuessedCorrectly=true;
                    totalRoundsWon++;
                }else if (userGuess >targetNumber){
                    System.out.println("Too high! Try again.");
                }else{
                    System.out.println("Too low! Try again.");
                }
                if(!hasGuessedCorrectly && attemptsTaken < maxAttempts){
                    System.out.println("Attempts remaining:"+(maxAttempts -attemptsTaken));
                }
            }
            
            if(!hasGuessedCorrectly){
                System.out.println("Game Over for this round! You have run out of attempts.");
                System.out.println("The correct number was:" +targetNumber);
            }
            
            //Step7:Display current score
            System.out.println("Current score -Rounds Won:" +totalRoundsWon);
            
            //step6:Ask user if they want to play another round 
            System.out.println("Do you want to play again? (yes/no):");
            String response=scanner.next().trim().toLowerCase();
            playAgain =response.equals("yes")|| response.equals("yes");       
            
    }
            System.out.println("\n Thank you for playing! Final Score - Total Rounds Won:" +totalRoundsWon);
            scanner.close();
            
        }         
}