/*
 * @Author: Esha Minhaj
 * Date: 13-March-2026
 * Course: COSC 1200 - Object-Oriented Programming 1
 * Assignment: Assignment 2 - Projectile Motion Game
 * Description: A two-player game where players attempt to hit each other
 * by entering velocity (power) and angle. The landing position is
 * calculated using projectile motion formulas.
 */

import java.util.Scanner;
import java.util.Random;

public class ProjectileGame {

    // Constants for game constraints and physics
    public static final double GRAVITY = 9.81;
    public static final double MIN_POWER = 1.0;
    public static final double MAX_POWER = 1000.0;
    public static final double MIN_ANGLE = 0.0;
    public static final double MAX_ANGLE = 180.0;
    public static final double MIN_POS = 0.0;
    public static final double MAX_POS = 120.0;
    public static final double HIT_THRESHOLD = 1.0;

    // Global Scanner and Random objects for use across functions
    public static Scanner input = new Scanner(System.in);
    public static Random random = new Random();

    public static void main(String[] args) {
        String player1, player2;
        int p1Score = 0;
        int p2Score = 0;
        String playAgain = "yes";

        // Initial setup - requesting player names
        System.out.println("Welcome to the Projectile Motion Game!");
        System.out.print("Enter Name for Player 1: ");
        player1 = input.nextLine();
        System.out.print("Enter Name for Player 2: ");
        player2 = input.nextLine();

        // Main game loop
        while (!playAgain.equalsIgnoreCase("no")) {
            int winner = runGame(player1, player2);

            if (winner == 1) {
                p1Score++;
                System.out.println(player1 + " wins the round!");
            } else {
                p2Score++;
                System.out.println(player2 + " wins the round!");
            }

            // Display current standings
            System.out.println("\n--- Current Standings ---");
            System.out.println(player1 + ": " + p1Score);
            System.out.println(player2 + ": " + p2Score);
            System.out.println("------------------------");

            System.out.print("\nWould you like to play another game? (yes/no): ");
            playAgain = input.next();
            input.nextLine(); // Clear buffer
        }

        System.out.println("\nFinal Result - " + player1 + ": " + p1Score + " | " + player2 + ": " + p2Score);
        System.out.println("Thanks for playing!");
        input.close();
    }

    /**
     * Prompts for and validates the power (velocity) input.
     */
    public static double getPower() {
        double power = -1.0;
        while (power < MIN_POWER || power > MAX_POWER) {
            System.out.print("Enter power (" + MIN_POWER + "-" + MAX_POWER + "): ");
            if (input.hasNextDouble()) {
                power = input.nextDouble();
                if (power < MIN_POWER || power > MAX_POWER) {
                    System.out.println("Invalid range. Try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                input.next(); // Clear invalid input
            }
        }
        return power;
    }

    /**
     * Prompts for and validates the angle input.
     */
    public static double getAngle() {
        double angle = -1.0;
        while (angle < MIN_ANGLE || angle > MAX_ANGLE) {
            System.out.print("Enter angle (" + MIN_ANGLE + "-" + MAX_ANGLE + "): ");
            if (input.hasNextDouble()) {
                angle = input.nextDouble();
                if (angle < MIN_ANGLE || angle > MAX_ANGLE) {
                    System.out.println("Invalid range. Try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                input.next(); // Clear invalid input
            }
        }
        return angle;
    }

    /**
     * Calculates landing x-coordinate based on velocity and angle.
     */
    public static double getShot(double startingX) {
        double v0 = getPower();
        double theta = Math.toRadians(getAngle());

        // Using dy = (v0 * sin(theta))t - 0.5 * g * t^2
        // To find t when dy = 0 (landing): t = (2 * v0 * sin(theta)) / g
        double t = (2 * v0 * Math.sin(theta)) / GRAVITY;

        // Calculate horizontal distance: x = (v0 * cos(theta)) * t + startingX
        double landingX = (v0 * Math.cos(theta)) * t + startingX;

        return landingX;
    }

    /**
     * Manages a single game round between two players.
     */
    public static int runGame(String p1Name, String p2Name) {
        double p1Pos = random.nextDouble() * MAX_POS;
        double p2Pos = random.nextDouble() * MAX_POS;
        int winner = 0;
        int turn = 1;

        System.out.println("\n--- Round Start ---");
        System.out.printf("%s is at %.2f\n", p1Name, p1Pos);
        System.out.printf("%s is at %.2f\n", p2Name, p2Pos);

        while (winner == 0) {
            double shotX;
            if (turn == 1) {
                System.out.println("\n" + p1Name + "'s turn!");
                shotX = getShot(p1Pos);
                System.out.printf("Shot landed at: %.2f\n", shotX);
                if (Math.abs(shotX - p2Pos) < HIT_THRESHOLD) {
                    winner = 1;
                }
                turn = 2;
            } else {
                System.out.println("\n" + p2Name + "'s turn!");
                shotX = getShot(p2Pos);
                System.out.printf("Shot landed at: %.2f\n", shotX);
                if (Math.abs(shotX - p1Pos) < HIT_THRESHOLD) {
                    winner = 2;
                }
                turn = 1;
            }
        }
        return winner;
    }
}