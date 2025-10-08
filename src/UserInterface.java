/**
 * @file: UserInterface.java
 * @Author: Yi Luo, luoy94

 * @Description: view module that displays the status of the game
 */

package src;

public class UserInterface {

    private static UserInterface visual = null;

    /** 
     * @brief constructor
     */
    private UserInterface() {}

    /**
     * @brief public static method for obtaining a single instance
     * @return an UserInterface object
     */
    public static UserInterface getInstance() {
        if (visual == null) {
            visual = new UserInterface();
        }
        return visual;
    }

    /**
     * @brief Display the board on the screen
     * @details print the board with row number at the left
     * and column number at the right
     * @param boardT the game board
     */
    public void printBoard(BoardT boardT) {
        int size = boardT.getSize();
        int[] legend = new int[size];
        for (int i = 0; i < size; i++) {
            legend[i] = i;
        }
        System.out.print("    ");
        for (int i : legend) {
            System.out.print(i + "   ");
        }
        System.out.println();
        System.out.println();
        for (int i = 0; i < size; i++) {
            System.out.print(legend[i] + "   ");
            for (int j = 0; j < size; j++) {
               System.out.print(boardT.getCell(i, j) + "   ");
            } 
            System.out.println();
        }
        System.out.println();
    }

}