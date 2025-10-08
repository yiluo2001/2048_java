/**
 * @file: TestBoardT.java
 * @Author: Yi Luo, luoy94

 * @Description: Tests the public interfaces of BoardT
 */

package src;

import org.junit.*;
import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Arrays;

public class TestBoardT {

    private BoardT board1;
    private BoardT board2;
    private BoardT board3;
    private BoardT board4;
    private BoardT board5;
    private BoardT board6;
    private BoardT board7;

    @Before
    public void setUp() {
        ArrayList<ArrayList<Integer>> temp1 = new ArrayList<ArrayList<Integer>>();
        temp1.add(new ArrayList<Integer>(Arrays.asList(2, 0, 0, 0)));
        temp1.add(new ArrayList<Integer>(Arrays.asList(2, 2, 0, 0)));
        temp1.add(new ArrayList<Integer>(Arrays.asList(2, 2, 2, 0)));
        temp1.add(new ArrayList<Integer>(Arrays.asList(2, 2, 2, 2)));
        this.board1 = new BoardT(temp1);

        ArrayList<ArrayList<Integer>> temp2 = new ArrayList<ArrayList<Integer>>();
        temp2.add(new ArrayList<Integer>(Arrays.asList(2, 4, 8, 16)));
        temp2.add(new ArrayList<Integer>(Arrays.asList(2, 4, 8, 0)));
        temp2.add(new ArrayList<Integer>(Arrays.asList(2, 4, 0, 0)));
        temp2.add(new ArrayList<Integer>(Arrays.asList(2, 0, 0, 0)));
        this.board2 = new BoardT(temp2);

        ArrayList<ArrayList<Integer>> temp3 = new ArrayList<ArrayList<Integer>>();
        temp3.add(new ArrayList<Integer>(Arrays.asList(2, 4, 8, 16)));
        temp3.add(new ArrayList<Integer>(Arrays.asList(32, 64, 128, 256)));
        temp3.add(new ArrayList<Integer>(Arrays.asList(512, 1024, 2048, 2)));
        temp3.add(new ArrayList<Integer>(Arrays.asList(4, 8, 16, 32)));
        this.board3 = new BoardT(temp3);

        this.board4 = new BoardT(4);
        this.board5 = new BoardT(16);

        ArrayList<ArrayList<Integer>> temp4 = new ArrayList<ArrayList<Integer>>();
        temp4.add(new ArrayList<Integer>(Arrays.asList(2, 4, 8, 16)));
        temp4.add(new ArrayList<Integer>(Arrays.asList(32, 64, 128, 256)));
        temp4.add(new ArrayList<Integer>(Arrays.asList(512, 0, 2048, 2)));
        temp4.add(new ArrayList<Integer>(Arrays.asList(4, 8, 16, 32)));
        this.board6 = new BoardT(temp4);

        ArrayList<ArrayList<Integer>> temp5 = new ArrayList<ArrayList<Integer>>();
        temp5.add(new ArrayList<Integer>(Arrays.asList(1024, 1024, 0, 0)));
        temp5.add(new ArrayList<Integer>(Arrays.asList(0, 0, 0, 0)));
        temp5.add(new ArrayList<Integer>(Arrays.asList(0, 0, 0, 0)));
        temp5.add(new ArrayList<Integer>(Arrays.asList(0, 0, 0, 0)));
        this.board7 = new BoardT(temp5);
    }

    @After
    public void tearDown() {
        this.board1 = null;
        this.board2 = null;
        this.board3 = null;
        this.board4 = null;
        this.board5 = null;
        this.board6 = null;
        this.board7 = null;
    }

    @Test
    public void testGetSize() {
        assertTrue(this.board1.getSize() == 4);
        assertTrue(this.board2.getSize() == 4);
        assertTrue(this.board3.getSize() == 4);
        assertTrue(this.board4.getSize() == 4);
        assertTrue(this.board5.getSize() == 16);
    }

    @Test
    public void testGetCell() {
        assertTrue(this.board1.getCell(0, 1) == 0);
        assertTrue(this.board2.getCell(0, 3) == 16);
        assertTrue(this.board3.getCell(2, 2) == 2048);
    }

    @Test
    public void testEmptyCells() {
        ArrayList<ArrayList<Integer>> temp1 = new ArrayList<ArrayList<Integer>>();
        temp1.add(new ArrayList<Integer>(Arrays.asList(0, 1)));
        temp1.add(new ArrayList<Integer>(Arrays.asList(0, 2)));
        temp1.add(new ArrayList<Integer>(Arrays.asList(0, 3)));
        temp1.add(new ArrayList<Integer>(Arrays.asList(1, 2)));
        temp1.add(new ArrayList<Integer>(Arrays.asList(1, 3)));
        temp1.add(new ArrayList<Integer>(Arrays.asList(2, 3)));
        assertTrue(compareArrayOfArray(this.board1.emptyCells(), temp1));

        ArrayList<ArrayList<Integer>> temp2 = new ArrayList<ArrayList<Integer>>();
        temp2.add(new ArrayList<Integer>(Arrays.asList(1, 3)));
        temp2.add(new ArrayList<Integer>(Arrays.asList(2, 2)));
        temp2.add(new ArrayList<Integer>(Arrays.asList(2, 3)));
        temp2.add(new ArrayList<Integer>(Arrays.asList(3, 1)));
        temp2.add(new ArrayList<Integer>(Arrays.asList(3, 2)));
        temp2.add(new ArrayList<Integer>(Arrays.asList(3, 3)));
        assertTrue(compareArrayOfArray(this.board2.emptyCells(), temp2));

        ArrayList<ArrayList<Integer>> temp3 = new ArrayList<ArrayList<Integer>>();
        assertTrue(compareArrayOfArray(this.board3.emptyCells(), temp3));
    }

    @Test
    public void testGenerateTwoOrFour() {
        for (int i = 0; i < 8; i++) {
            int score1 = board4.getScore();
            board4.generateTwoOrFour();
            board4.updateScore();
            int score2 = board4.getScore();
            assertTrue(score2 - score1 == 2 || score2 - score1 == 4);
        }
        board6.generateTwoOrFour();
        assertTrue(board6.getCell(2, 1) == 2 || board6.getCell(2, 1) == 4);
    }

    @Test
    public void testGetScore() {
        assertTrue(board1.getScore() == 20);
        assertTrue(board2.getScore() == 52);
        assertTrue(board3.getScore() == 4156);
        assertTrue(board4.getScore() == 4 || board4.getScore() == 6 || board4.getScore() == 8);
        assertTrue(board5.getScore() == 4 || board5.getScore() == 6 || board5.getScore() == 8);
    }

    @Test
    public void testUpdateScore() {
        for (int i = 0; i < 8; i++) {
            int score1 = board4.getScore();
            board4.generateTwoOrFour();
            board4.updateScore();
            int score2 = board4.getScore();
            assertTrue(score2 - score1 == 2 || score2 - score1 == 4);
        }
    }

    @Test
    public void testGetStatus() {
        assertTrue(board1.getStatus() == true);
        assertTrue(board2.getStatus() == true);
        assertTrue(board3.getStatus() == false);
        assertTrue(board4.getStatus() == true);
        assertTrue(board5.getStatus() == true);
        assertTrue(board6.getStatus() == true);
    }

    @Test
    public void testUpdateStatus() {
        board6.generateTwoOrFour();
        board6.updateStatus();
        assertTrue(board6.getStatus() == false);
    }

    @Test
    public void testGetWin() {
        assertTrue(board1.getWin() == false);
        assertTrue(board2.getWin() == false);
        assertTrue(board3.getWin() == true);
        assertTrue(board4.getWin() == false);
        assertTrue(board5.getWin() == false);
        assertTrue(board6.getWin() == true);
        assertTrue(board7.getWin() == false);
    }

    @Test
    public void testUpdateWin() {
        board7.moveLeft();
        // updateWin() is called in the end of moveLeft()
        assertTrue(board7.getWin() == true);
    }

    @Test
    public void testMoveLeft() {
        board1.moveLeft();
        assertTrue(board1.getCell(0, 0) == 2);

        assertTrue(board1.getCell(1, 0) == 4);

        assertTrue(board1.getCell(2, 0) == 4);
        assertTrue(board1.getCell(2, 1) == 2);

        assertTrue(board1.getCell(3, 0) == 4);
        assertTrue(board1.getCell(3, 1) == 4);
    }

    @Test
    public void testMoveRight() {
        board1.moveRight();
        assertTrue(board1.getCell(0, 3) == 2);

        assertTrue(board1.getCell(1, 3) == 4);

        assertTrue(board1.getCell(2, 3) == 4);
        assertTrue(board1.getCell(2, 2) == 2);

        assertTrue(board1.getCell(3, 3) == 4);
        assertTrue(board1.getCell(3, 2) == 4);
    }

    @Test
    public void testMoveUp() {
        board2.moveUp();
        assertTrue(board2.getCell(0, 0) == 4);
        assertTrue(board2.getCell(1, 0) == 4);

        assertTrue(board2.getCell(0, 1) == 8);
        assertTrue(board2.getCell(1, 1) == 4);

        assertTrue(board2.getCell(0, 2) == 16);

        assertTrue(board2.getCell(0, 3) == 16);
    }

    @Test
    public void testMoveDown() {
        board2.moveDown();
        assertTrue(board2.getCell(3, 0) == 4);
        assertTrue(board2.getCell(2, 0) == 4);

        assertTrue(board2.getCell(3, 1) == 8);
        assertTrue(board2.getCell(2, 1) == 4);

        assertTrue(board2.getCell(3, 2) == 16);

        assertTrue(board2.getCell(3, 3) == 16);
    }

    private boolean compareArrayOfArray(ArrayList<ArrayList<Integer>> x, ArrayList<ArrayList<Integer>> y) {
        for (ArrayList<Integer> i : x) {
            boolean temp = false;
            for (ArrayList<Integer> j : y) {
                if (i.equals(j)) {
                    temp = true;
                }
            }
            if (! temp) {
                return false;
            }
        }
        for (ArrayList<Integer> j : x) {
            boolean temp = false;
            for (ArrayList<Integer> i : y) {
                if (i.equals(j)) {
                    temp = true;
                }
            }
            if (! temp) {
                return false;
            }
        }
        return true;
    }

}