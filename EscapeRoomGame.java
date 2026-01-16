/*
 * Name: Ridham Gupta
 * Assignment Number: 15
 * Date:08/01/2025
 * I am creating a code for a game which acts as a excape room, and in order to escape the school you need to 
 * solve riddles and make the right decisions. This also tests their personality on the basis of their decison making.
*/
import java.util.Random;
import java.util.Scanner;

public class EscapeRoomGame {

    // Tools
    static Scanner input = new Scanner(System.in);
    static Random rand = new Random();

    // Game state
    static int lives;
    static boolean escaped;
    static boolean secretEscape;
    static boolean lifeRiddleUsed;
    static boolean tookRisk;

    static String playerName;
    static int currentRoom;

    // Hidden personality tracker
    static int reckless;
    static int careful;

    public static void main(String[] args) {

        boolean playAgain = true;

        while (playAgain) {

            // Reset all values
            lives = 3;
            escaped = false;
            secretEscape = false;
            lifeRiddleUsed = false;
            tookRisk = false;

            reckless = 0;
            careful = 0;
            currentRoom = 1;

            startGame();

            // Main game loop
            while (lives > 0 && !escaped) {

                // One-time extra life chance
                if (lives == 1 && !lifeRiddleUsed) {
                    lifeRiddle();
                }

                if (currentRoom == 1) {
                    roomOne();
                } 
                else if (currentRoom == 2) {
                    roomTwo();
                } 
                else if (currentRoom == 3) {
                    finalRoom();
                }
            }

            showEnding();
            playAgain = restartOption();
        }

        System.out.println("Thanks for playing!");
    }

    // -------------------- INTRODUCTION --------------------
    public static void startGame() {
        System.out.println("\nESCAPE THE SCHOOL");
        System.out.print("Enter your name: ");
        playerName = input.next();

        System.out.println("\nIt's late evening, " + playerName + ".");
        System.out.println("The school is silent. The doors lock behind you.");
        System.out.println("Lives: " + lives);
    }

    // -------------------- ROOM 1 --------------------
    public static void roomOne() {

        System.out.println("\nROOM 1: The Keypad Door");
        System.out.println("Choose a number between 1 and 5.");

        int lockCode = rand.nextInt(5) + 1;

        System.out.print("Your guess: ");
        int guess = input.nextInt();

        if (guess == lockCode) {
            System.out.println("The door unlocks!");
            careful++;
            currentRoom = 2;
        } else {
            System.out.println("Wrong choice.");
            reckless++;
            lives--;

            // Personality test
            if (reckless > careful) {
                System.out.println("Your reckless choice cost you dearly...");
            }

            System.out.println("Lives left: " + lives);
        }
    }

    // -------------------- ROOM 2 --------------------
    public static void roomTwo() {

        System.out.println("\nROOM 2: The Riddle Room");

        if (lives == 1) {
            System.out.println("A faint message appears: 'It consumes everything...'");
        }
    // Question to them
        System.out.println("I am always hungry, I must always be fed.");
        System.out.println("The finger I touch will soon turn red.");
        System.out.println("A) Fire   B) Dragon   C) Lava");
   
    // Answer to the question
        System.out.print("Your answer: ");
        String answer = input.next().toUpperCase();
    
   // What happens after the answer
        if (answer.equals("A")) {
            System.out.println("Correct!");
            careful++;
            currentRoom = 3;
        } else {
            System.out.println("Wrong answer.");
            reckless++;
            lives--;
            System.out.println("Lives left: " + lives);
        }
    }

    // -------------------- FINAL ROOM --------------------
    public static void finalRoom() {

        System.out.println("\nFINAL ROOM: The Exit");
        System.out.println("The exit door stands before you.");

        System.out.println("\nWhat will you do?");
        System.out.println("1) Escape now (safe)");
        System.out.println("2) Take a risk for a better outcome");

        System.out.print("Choice: ");
        int decision = input.nextInt();

        // SAFE CHOICE
        if (decision == 1) {
            escaped = true;
            return;
        }

        // RISK PATH
        tookRisk = true;

        System.out.println("\nThree buttons appear:");
        System.out.println("1) Red");
        System.out.println("2) Blue");
        System.out.println("3) Green (unused)");

        int safeButton = rand.nextInt(2) + 1;

        System.out.print("Choose a button (1-3): ");
        int choice = input.nextInt();

        if (choice == 3 && lives == 3) {
            secretEscape = true;
            escaped = true;
        }
        else if (choice == safeButton) {
            escaped = true;
        }
        else {
            lives--;
            System.out.println("Trap activated!");
            System.out.println("Lives left: " + lives);
        }
    }

    // -------------------- EXTRA LIFE RIDDLE --------------------
    public static void lifeRiddle() {

        lifeRiddleUsed = true;

        System.out.println("\nA mysterious voice whispers...");
        System.out.println("'Answer this riddle to regain strength.'");

        System.out.println("What has keys but can't open locks?");
        System.out.print("Your answer: ");

        String answer = input.next().toLowerCase();

        if (answer.contains("piano")) {
            System.out.println("Correct! You gain 2 lives.");
            lives += 2;
        } else {
            System.out.println("Wrong... the chance fades.");
        }

        System.out.println("Lives: " + lives);
    }

    // -------------------- ENDINGS --------------------
    public static void showEnding() {

        System.out.println();

        if (secretEscape) {
            System.out.println("SECRET ENDING");
            System.out.println("You found a hidden path and vanished unnoticed.");
        }
        else if (escaped && lives == 3) {
            System.out.println("PERFECT ENDING");
            System.out.println("You escaped flawlessly.");
        }
        else if (escaped) {
            System.out.println("YOU ESCAPED");
            System.out.println("Barely, but alive.");
        }
        else {
            System.out.println("BAD ENDING");
            System.out.println("The darkness closes in...");
        }

        // Reveal personality
        System.out.println("\nPersonality Result:");
        if (careful > reckless) {
            System.out.println("You played carefully and thoughtfully.");
        } else {
            System.out.println("You relied on risky decisions.");
        }
    }

    // -------------------- RESTART --------------------
    public static boolean restartOption() {

        System.out.print("\nPlay again? (Y/N): ");
        String choice = input.next().toUpperCase();
        return choice.equals("Y");
    }
}



