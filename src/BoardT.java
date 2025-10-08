/**
 * @File: BoardT.java
 * @Author: Yi Luo, luoy94

 * @Description: a model module for storing the state and status of the game
 */

package src;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class BoardT {

    private int size;
    private ArrayList<ArrayList<Integer>> board;
    private int score;
    private boolean status;
    private boolean win;

    /**
     * @brief constructor used for testing
     * @details Generates a board using a 4 x 4 list
     * @param board a 4 x 4 list
     */
    public BoardT(ArrayList<ArrayList<Integer>> board) {
        this.size = 4;
        this.board = board;
        this.score = 0;
        this.status = true;
        this.win = false;
        this.updateScore();
        this.updateStatus();
        this.updateWin();
    }

    /**
     * @brief constructor
     * @details Generates a board with two randomly 2 or 4
     * @param size the size of the board (size x size)
     */
    public BoardT(int size) {
        this.size = size;
        this.board = new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i < size; i++) {
            ArrayList<Integer> temp = new ArrayList<Integer>();
            for (int j = 0; j < size; j++) {
                temp.add(0);
            }
            this.board.add(temp);
        }
        this.score = 0;
        this.status = true;
        this.win = false;
        this.generateTwoOrFour();
        this.generateTwoOrFour();
        this.updateScore();
        this.updateStatus();
        this.updateWin();
    }

    /**
     * @brief Gets the size of the board
     * @return size
     */
    public int getSize() {
        return this.size;
    }

    /**
     * @brief Gets the value of a cell at given i and j
     * @param i row number
     * @param j column number
     * @return an int representing the value of a cell
     */
    public int getCell(int i, int j) {
        return (int) this.board.get(i).get(j);
    }

    /**
     * @brief Gets the empty cells of a board
     * @details A cell can be represented by its coordinates
     * @return a list containing the coordinates of the empty cells
     */
    public ArrayList<ArrayList<Integer>> emptyCells() {
        ArrayList<ArrayList<Integer>> res = new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                if (getCell(i, j) == 0) {
                    res.add(new ArrayList<Integer>(Arrays.asList(i, j)));
                }
            }
        }
        return res;
    }

    /**
     * @brief Generates randomly 2 or 4 in the board
     * @details One of the empty cells (if there is any) will be randomly chosen
     * to have a value of randomly 2 or 4
     */
    public void generateTwoOrFour() {
        if (emptyCells().size() == 0) {
            return;
        }
        int min = 0;
        int max = emptyCells().size() - 1;
        int random_int = (int) (Math.random() * (max - min + 1) + min);
        int i = emptyCells().get(random_int).get(0);
        int j = emptyCells().get(random_int).get(1);
        this.board.get(i).set(j, twoOrFour());
    }

    /** 
     * @brief Gets the score of the board
     * @return score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * @brief Updates of score of the game
     * @details The score of a board is equal to the sum of all the values of all the cells
     */
    public void updateScore() {
        int res = 0;
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                res += this.getCell(i, j);
            }
        }
        this.score = res;
    }

    /** 
     * @brief Gets the status of the game
     * @return status
     */
    public boolean getStatus() {
        return this.status;
    }

    /**
     * @brief Updates of status of the game
     * @details The status of a game is false if
     * there is no empty cell and no adjacent cells have the same value
     */
    public void updateStatus() {
        if (emptyCells().size() != 0) {
            return;
        }
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size - 1; j++) {
                if (getCell(i, j) == getCell(i, j + 1)) {
                    return;
                }
                if (getCell(j, i) == getCell(j + 1, i)) {
                    return;
                }
            }
        }
        this.status = false;
    }

    /** 
     * @brief Gets the winning status of the board
     * @return win
     */
    public boolean getWin() {
        return this.win;
    }

    /**
     * @brief Updates of winning status of the game
     * @details The game is won if at least one of the cells has a
     * value of at least 2048
     */
    public void updateWin() {
        boolean res = false;
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                if (getCell(i, j) >= 2048) {
                    res = true;
                }
            }
        }
        this.win = res;
    }

    /**
     * @brief Moves the cells of the board to the left
     * @details All the cells will be moved to the left.
     * If there are two cells of the same number, merge them into one.
     * If there are three cells of the same number, merge the left two.
     */
    public void moveLeft() {
        boolean changed = false;
        for (int i = 0; i < this.size; i++) {
            ArrayList<Integer> row = this.board.get(i);
            ArrayList<Integer> temp1 = new ArrayList<Integer>();
            ArrayList<Integer> temp2 = new ArrayList<Integer>();
            for (int j : row) {
                if (j != 0) {
                    temp1.add(j);
                }
            }
            temp2 = mergeTemp(temp1);
            for (int l = 0; l < temp2.size(); l++) {
                if (row.get(l) != temp2.get(l)) {
                    changed = true;
                }
                row.set(l, temp2.get(l));
            }
            for (int l = temp2.size(); l < this.size; l++) {
                if (row.get(l) != 0) {
                    changed = true;
                }
                row.set(l, 0);
            }
        }
        if (changed) {
            this.generateTwoOrFour();
            this.updateScore();
            this.updateStatus();
            this.updateWin();
        }
    }

    /**
     * @brief Moves the cells of the board to the right
     * @details All the cells will be moved to the right.
     * If there are two cells of the same number, merge them into one.
     * If there are three cells of the same number, merge the right two.
     */
    public void moveRight() {
        boolean changed = false;
        for (int i = 0; i < this.size; i++) {
            ArrayList<Integer> row = this.board.get(i);
            ArrayList<Integer> temp1 = new ArrayList<Integer>();
            ArrayList<Integer> temp2 = new ArrayList<Integer>();
            for (int j : row) {
                if (j != 0) {
                    temp1.add(j);
                }
            }
            Collections.reverse(temp1);
            temp2 = mergeTemp(temp1);
            for (int l = 0; l < temp2.size(); l++) {
                if (row.get((this.size - 1) - l) != temp2.get(l)) {
                    changed = true;
                }
                row.set((this.size - 1) - l, temp2.get(l));
            }
            for (int l = temp2.size(); l < this.size; l++) {
                if (row.get((this.size - 1) - l) != 0) {
                    changed = true;
                }
                row.set((this.size - 1) - l, 0);
            }
        }
        if (changed) {
            this.generateTwoOrFour();
            this.updateScore();
            this.updateStatus();
            this.updateWin();
        }
    }

    /**
     * @brief Moves the cells of the board up
     * @details All the cells will be moved up.
     * If there are two cells of the same number, merge them into one.
     * If there are three cells of the same number, merge the upper two.
     */
    public void moveUp() {
        boolean changed = false;
        for (int i = 0; i < this.size; i++) {
            ArrayList<Integer> temp1 = new ArrayList<Integer>();
            ArrayList<Integer> temp2 = new ArrayList<Integer>();
            for (int j = 0; j < this.size; j++) {
                if (this.board.get(j).get(i) != 0) {
                    temp1.add(this.board.get(j).get(i));
                }
            }
            temp2 = mergeTemp(temp1);
            for (int l = 0; l < temp2.size(); l++) {
                if (this.board.get(l).get(i) != temp2.get(l)) {
                    changed = true;
                }
                this.board.get(l).set(i, temp2.get(l));
            }
            for (int l = temp2.size(); l < this.size; l++) {
                if (this.board.get(l).get(i) != 0) {
                    changed = true;
                }
                this.board.get(l).set(i, 0);
            }
        }
        if (changed) {
            this.generateTwoOrFour();
            this.updateScore();
            this.updateStatus();
            this.updateWin();
        }
    }

    /**
     * @brief Moves the cells of the board down
     * @details All the cells will be moved down.
     * If there are two cells of the same number, merge them into one.
     * If there are three cells of the same number, merge the lower two.
     */
    public void moveDown() {
        boolean changed = false;
        for (int i = 0; i < this.size; i++) {
            ArrayList<Integer> temp1 = new ArrayList<Integer>();
            ArrayList<Integer> temp2 = new ArrayList<Integer>();
            for (int j = 0; j < this.size; j++) {
                if (this.board.get(j).get(i) != 0) {
                    temp1.add(this.board.get(j).get(i));
                }
            }
            Collections.reverse(temp1);
            temp2 = mergeTemp(temp1);
            for (int l = 0; l < temp2.size(); l++) {
                if (this.board.get((this.size - 1) - l).get(i) != temp2.get(l)) {
                    changed = true;
                }
                this.board.get((this.size - 1) - l).set(i, temp2.get(l));
            }
            for (int l = temp2.size(); l < this.size; l++) {
                if (this.board.get((this.size - 1) - l).get(i) != 0) {
                    changed = true;
                }
                this.board.get((this.size - 1) - l).set(i, 0);
            }
        }
        if (changed) {
            this.generateTwoOrFour();
            this.updateScore();
            this.updateStatus();
            this.updateWin();
        }
    }

    /**
     * @brief Merges elements of a list
     * @details The elements of the given list will be merged to the left, such that
     * if there are two cells of the same number, merge them into one,
     * and if there are three cells of the same number, merge left two.
     * @param temp1 given list
     * @return a list which is the given list after merging
     */
    private ArrayList<Integer> mergeTemp(ArrayList<Integer> temp1) {
        ArrayList<Integer> temp2 = new ArrayList<Integer>();
        int k = 0;
        while (k < temp1.size()) {
            if (k + 1 < temp1.size() && temp1.get(k).equals(temp1.get(k + 1))) {
                temp2.add(temp1.get(k) * 2);
                k = k + 2;
            } else {
                temp2.add(temp1.get(k));
                k++;
            }
        }
        return temp2;
    }

    /**
     * @brief Generates randomly 2 or 4
     * @return an int, randomly either 2 or 4
     */
    private int twoOrFour() {
        int min = 0;
        int max = 1;
        int random_int = (int)(Math.random() * (max - min + 1) + min);
        if (random_int == 0) {
            return 2;
        } else {
            return 4;
        }
    }

}