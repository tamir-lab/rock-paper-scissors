package com.pluralsight;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //here is going to be code
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        //DECLARE VARIABLES
        String playerChoice;
        String computerChoice;

        String[] choices = {"rock", "paper", "scissors"};
        boolean isPlaying = true;

        //PLAYER'S CHOICE
        do {System.out.print("Rock, paper, scissors! Enter your choice:");
            playerChoice = scanner.nextLine().trim();
            if (!playerChoice.equalsIgnoreCase("rock")&&
                    !playerChoice.equalsIgnoreCase("paper")&&
                    !playerChoice.equalsIgnoreCase("scissors")){
                System.out.println("Invalid choice. PLease make a choice out of options:");
                break;
            }
            //COMPUTERS CHOICE
            computerChoice = choices[random.nextInt(3)];
            System.out.println("Computer's choice is:" + computerChoice);
            //CONDITIONS
            if(playerChoice.equalsIgnoreCase(computerChoice)){
                System.out.println("It's a tie!");

            }
            else if ((playerChoice.equalsIgnoreCase("rock")&& computerChoice.equalsIgnoreCase("scissors"))
                    || (playerChoice.equalsIgnoreCase("paper") &&computerChoice.equalsIgnoreCase("rock")) ||
                    (playerChoice.equalsIgnoreCase("scissors") && computerChoice.equalsIgnoreCase("paper"))) {
                System.out.println("You won!");
            }
            else {
                System.out.println("You Lost.");
            }
            System.out.println("Do you want to play again?Y/N");
            String answer = scanner.nextLine();
            if(!answer.equalsIgnoreCase("y")){
                isPlaying = false;
            }
        }
        while (isPlaying);
        System.out.println("Thank you for playing!");

        //PLAY AGAIN
        //EXIT MESSAGE
        scanner.close();
    }
}
