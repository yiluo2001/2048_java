/**
 * @file: GameController.java
 * @Author: Yi Luo, luoy94

 * @Description: controller module that handles inputs and links model and view module
 */

package src;

import java.util.Scanner;

public class GameController {

    private BoardT model;
    private UserInterface view;
    private static GameController controller = null;

    private Scanner keyboard = new Scanner(System.in);

    /**
     * @brief constructor
     * @param model - model module (BoardT)
     * @param view - view module (UseInterface)
     */
    private GameController(BoardT model, UserInterface view) {
        this.model = model;
        this.view = view;
    }

    /**
     * @brief public static method for obtaining a single instance
     * @param model - model module (BoardT)
     * @param view - view module (UseInterface)
     * @return the single GameController object
     */
    public static GameController getInstance(BoardT model, UserInterface view) { 
        if (controller == null) {
            controller = new GameController(model, view); 
        }
        return controller;
    } 

    /**
     * @brief initialize the game
     * @param size the size of the board (size x size)
     */
    public void initializeGame(int size) {
        this.model = new BoardT(size);
    }

    /**
     * @brief takes the input from the user through keyboard
     * @return the input
     */
    public String readInput() {
        return keyboard.nextLine();
    }

    /**
     * @brief gets the game score from the board
     * @return gets the game score from the board
     */
    public int getScore() {
        return this.model.getScore();
    }

    /**
     * @brief gets the game status from the board
     * @return gets the game status from the board
     */
    public boolean getStatus() {
        return this.model.getStatus();
    }

    /**
     * @brief gets the game winning status from the board
     * @return gets the game winning status from the board
     */
    public boolean getWin() {
        return this.model.getWin();
    }

    /**
     * @brief updates the view module to display the board
     */
    public void displayBoard() {
        view.printBoard(model);
    }

    /**
     * @brief runs the game
     */
    public void runGame() {
        String input;
        boolean goodInput;
        do {
            do {
                System.out.println("Enter board size like 4, 5, 6, etc.");
                input = readInput();
                try {
                    if (Integer.valueOf(input) < 4) {
                        System.out.println("Invalid Input");
                        goodInput = false;
                    }
                    else {
                        goodInput = true;
                    }
                }
                catch (Exception e) {
                    System.out.println("Invalid Input");
                    goodInput = false;
                }
            } while (! goodInput);
            initializeGame(Integer.valueOf(input));
            while (getStatus() == true && !(input.equals("n")) && !(input.equals("e"))) {
                displayBoard();
                System.out.println("Score: " + getScore());
                System.out.println("Enter w/a/s/d to play, n for new game, e to exit.");
                if (getWin()) {
                    System.out.println("You won. But you can keep on playing.");
                }
                input = readInput();
                switch (input) {
                    case "w":
                        this.model.moveUp();
                        break;
                    case "a":
                        this.model.moveLeft();
                        break;
                    case "s":
                        this.model.moveDown();
                        break;
                    case "d":
                        this.model.moveRight();
                        break;
                    case "n":
                        break;
                    case "e":
                        break;
                    default:
                        System.out.println("Invalid Input");
                }
            }
        } while (!input.equals("e"));
    }

}