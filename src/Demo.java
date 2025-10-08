/**
 * @file: Demo.java
 * @Author: Yi Luo, luoy94

 * @Description: Runs the game (client code)
 */

import src.BoardT;
import src.UserInterface;
import src.GameController;

public class Demo {

    public static void main(String[] args) {
        BoardT model = new BoardT(4);
        UserInterface view = UserInterface.getInstance();
        GameController game = GameController.getInstance(model, view);
        game.runGame();
    }

}