/************************************************************
 * Rock, Paper, Scissors Game - Multi-player & Statistics
 * Course: Java Fundamentals
 * Project 1: Interactive game with single and two-player modes
 ************************************************************/

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        // Game statistics
        int singlePlayerWins = 0;
        int singlePlayerLosses = 0;
        int singlePlayerTies = 0;
        
        int player1Wins = 0;
        int player2Wins = 0;
        int multiplayerTies = 0;
        
        String[] choices = {"Rock", "Paper", "Scissors"};
        int option = 0;
        
        while (option != 3) {
            // Main menu
            System.out.println("\n===== Rock, Paper, Scissors =====");
            System.out.println("------------ Options ------------");
            System.out.println("0 - Play vs Computer");
            System.out.println("1 - Two Player Mode");
            System.out.println("2 - View Statistics");
            System.out.println("3 - Exit");
            System.out.println("---------------------------------");
            System.out.print("Enter option: ");
            option = scanner.nextInt();
            
            // Option 1: Single Player
            if (option == 0) {
                System.out.println("\n----- Rock, Paper, Scissors -----");
                System.out.println("Select: 0 - Rock, 1 - Paper, 2 - Scissors");
                System.out.print("Your choice: ");
                int playerChoice = scanner.nextInt();
                
                if (playerChoice >= 0 && playerChoice <= 2) {
                    int computerChoice = random.nextInt(3);
                    
                    System.out.println("Computer chose: " + choices[computerChoice]);
                    System.out.println("You chose: " + choices[playerChoice]);
                    
                    if (playerChoice == computerChoice) {
                        System.out.println("RESULT: It's a tie!");
                        singlePlayerTies++;
                    } else if ((playerChoice == 0 && computerChoice == 2) || 
                               (playerChoice == 1 && computerChoice == 0) || 
                               (playerChoice == 2 && computerChoice == 1)) {
                        System.out.println("RESULT: You win!");
                        singlePlayerWins++;
                    } else {
                        System.out.println("RESULT: You lose!");
                        singlePlayerLosses++;
                    }
                } else {
                    System.out.println("Invalid choice!");
                    continue;
                }
            }
            // Option 2: Two Player
            else if (option == 1) {
                System.out.println("\n----- Two Player Mode -----");
                System.out.println("----- Player 1's Turn -----");
                System.out.println("Select: 0 - Rock, 1 - Paper, 2 - Scissors");
                System.out.print("Player 1 choice: ");
                int player1Choice = scanner.nextInt();
                
                System.out.println("\n----- Player 2's Turn -----");
                System.out.println("Select: 0 - Rock, 1 - Paper, 2 - Scissors");
                System.out.print("Player 2 choice: ");
                int player2Choice = scanner.nextInt();
                
                if (player1Choice >= 0 && player1Choice <= 2 && 
                    player2Choice >= 0 && player2Choice <= 2) {
                    
                    System.out.println("\nPlayer 1 chose: " + choices[player1Choice]);
                    System.out.println("Player 2 chose: " + choices[player2Choice]);
                    
                    if (player1Choice == player2Choice) {
                        System.out.println("RESULT: It's a tie!");
                        multiplayerTies++;
                    } else if ((player1Choice == 0 && player2Choice == 2) || 
                               (player1Choice == 1 && player2Choice == 0) || 
                               (player1Choice == 2 && player2Choice == 1)) {
                        System.out.println("RESULT: Player 1 wins!");
                        player1Wins++;
                    } else {
                        System.out.println("RESULT: Player 2 wins!");
                        player2Wins++;
                    }
                } else {
                    System.out.println("Invalid choice!");
                    continue;
                }
            }
            // Option 3: Statistics
            else if (option == 2) {
                System.out.println("\n===== STATISTICS =====");
                System.out.println("\nSingle Player Stats:");
                System.out.println("Wins: " + singlePlayerWins);
                System.out.println("Losses: " + singlePlayerLosses);
                System.out.println("Ties: " + singlePlayerTies);
                
                System.out.println("\nMultiplayer Stats:");
                System.out.println("Player 1 Wins: " + player1Wins);
                System.out.println("Player 2 Wins: " + player2Wins);
                System.out.println("Ties: " + multiplayerTies);
            }
            // Option 4: Exit
            else if (option == 3) {
                System.out.println("\n===== Final Statistics =====");
                System.out.println("\nSingle Player Stats:");
                System.out.println("Wins: " + singlePlayerWins);
                System.out.println("Losses: " + singlePlayerLosses);
                System.out.println("Ties: " + singlePlayerTies);
                
                System.out.println("\nMultiplayer Stats:");
                System.out.println("Player 1 Wins: " + player1Wins);
                System.out.println("Player 2 Wins: " + player2Wins);
                System.out.println("Ties: " + multiplayerTies);
                
                System.out.println("\nThanks for playing!");
                break;
            } else {
                System.out.println("Please enter a valid option!");
            }
        }
        
        scanner.close();
    }
}
