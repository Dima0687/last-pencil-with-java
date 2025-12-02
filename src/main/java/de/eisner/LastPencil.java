package de.eisner;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class LastPencil {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();
    private static final String[] players = {"John", "Jack"};
    private static int pencils;
    private static String player;

    public static void main(String[] args) {
        startGame();
        printWinner();
    }

    /**
     * Purpose of this method is to <b>start</b> the game
     */
    private static void startGame() {
        askForAmountOfPencils();
        askForFirstPlayerName();

        runGame();
    }

    /**
     *  Purpose of this method is to <b>run</b> the game
     */
    private static void runGame() {
        do {
            printPencils();
            printWhosTurnItIs();
            move();
        } while (!isGameOver());
    }

    /**
     * This method <b>checks</b> if it is Players <b>turn</b> or the bots turn
     */
    private static boolean isBotTurn() {
        return "jack".equalsIgnoreCase(player);
    }

    /**
     * If it is bots turn it calls the <code>{@link #botMove()}</code> method otherwise
     * it will call the <code>{@link #askForAmountOfPencilsToTake()}</code>
     */
    private static void move() {
        if (isBotTurn()) {
            botMove();
        } else {
            askForAmountOfPencilsToTake();
        }

        switchPlayer();
    }

    /**
     * The methods only purpose is to switch the player from bot to player and vise versa.
     */
    private static void switchPlayer() {
        player = players[1].equalsIgnoreCase(player) ? players[0] : players[1];
    }

    /**
     * Asks the user how many pencils to place on the "board".
     * Checks if the input is numeric and the number is a positive one.
     */
    private static void askForAmountOfPencils() {
        System.out.println("How many pencils would you like to use: ");
        while (true) {
            String input = scanner.nextLine().trim();
            boolean isNumeric = input.chars().allMatch(Character::isDigit);

            if(!isNumeric || input.isEmpty()) {
                System.out.println("The number of pencils should be numeric");
                continue;
            }

            int tmp = Integer.parseInt(input);

            if (tmp < 1) {
                System.out.println("The number of pencils should be positive");
                continue;
            }

            pencils = tmp;
            break;
        }
    }

    /**
     * This Method asks the user who should start with the Game.
     * The Player "John" or the Bot "Jack"
     * If you type something else then one of the possible choices, it will
     * print a hint and asks the player to type again.
     */
    private static void askForFirstPlayerName() {
        String player1 = players[0];
        String player2 = players[1];
        System.out.printf("Who will be the first (%s, %s):%n", player1, player2);
        while (true) {
            String input = scanner.nextLine().trim();
            boolean contains = Arrays.stream(players)
                    .anyMatch(n -> n.equalsIgnoreCase(input));
            if (!contains) {
                System.out.printf("Choose between '%s' and '%s'%n", player1, player2);
                continue;
            }
            player = input;
            break;
        }
    }

    /**
     * The method accepts the input for how many pencils the user wants to take.
     * If the user inputs values lower 1 or higher 3 or even no numeric one,
     * a hint with possible values will be printed.
     * If the user wants to take more pencils than the "board" has, it will also
     * print a hint to the player.
     */
    private static void askForAmountOfPencilsToTake() {
        while (true) {
            String input = scanner.nextLine().trim();
            int[] allowed = {1,2,3};
            boolean isValid = Arrays.stream(allowed)
                    .anyMatch(i -> input.equals(String.valueOf(i)));


            if (!isValid) {
                System.out.println("Possible values: '1', '2' or '3'");
                continue;
            }

            int value = Integer.parseInt(input);

            int amountAfterTaken = pencils - value;
            if (amountAfterTaken < 0) {
                System.out.println("Too many pencils were taken");
                continue;
            }

            pencils = amountAfterTaken;
            break;
        }
    }

    /**
     * When the bot is on the losing position he will get a random number between the allowed border (1, 3)
     * When the bot is in a winning position, it determines the corresponding number of pencils it should take.
     * Look at the modulo statements to know when the bot is in a winning position
     * If the number of pencils due based on the random number is too high,
     * it calls the method again until it is successful.
     */
    private static void botMove() {
        // losing position
        int pencilsToTake = random.nextInt(1, 3);

        // winning position
        if (pencils % 4 == 0) {
            pencilsToTake = 3;
        } else if (pencils % 4 == 3) {
            pencilsToTake = 2;
        } else if (pencils % 4 == 2) {
            pencilsToTake = 1;
        }

        // to less pencil, try again
        if (pencils < pencilsToTake) {
            botMove();
            return;
        }

        System.out.println(pencilsToTake);
        pencils -= pencilsToTake;
    }

    /**
     * A simple console printer. It prints pipes (pencils) on the console.
     */
    private static void printPencils() {
        for (int i = 0; i < pencils; i++) {
            System.out.print("|");
        }
        System.out.println();
    }

    /**
     * A simple console printer. It prints who's turn it is.
     */
    private static void printWhosTurnItIs() {
        System.out.printf("%s's turn!%n", player);
    }

    /**
     * A simple console printer. It prints out who won.
     */
    private static void printWinner() {
        System.out.printf("%s won!", player);
    }

    /**
     * Checks the winning / losing condition
     */
    private static boolean isGameOver() {
        return pencils == 0;
    }
}