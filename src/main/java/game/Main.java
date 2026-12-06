package game;

import game.interfaces.AttemptLimit;
import game.interfaces.GameBoard;
import game.interfaces.GameRules;
import game.interfaces.GameView;
import game.interfaces.Player;
import game.interfaces.WordDictionary;
import game.service.ConsoleGameView;
import game.service.ConsoleHumanPlayer;
import game.service.DefaultGameBoard;
import game.service.FileWordDictionary;
import game.service.RandomAttemptLimit;
import game.service.SimpleAiPlayer;
import game.service.StandardWordleRules;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        WordDictionary dictionary = new FileWordDictionary("/words.txt");
        AttemptLimit attemptLimit = new RandomAttemptLimit();
        GameRules rules = new StandardWordleRules();
        GameBoard board = new DefaultGameBoard(rules);
        GameView view = new ConsoleGameView();

        System.out.println("Хто грає? 1 - людина, 2 - комп'ютер");
        String choice = "1";
        if(scanner.hasNextLine()){
            choice = scanner.nextLine().trim();
        }

        Player player;
        if (choice.equals("2")) {
            player = new SimpleAiPlayer(dictionary, rules);
        } else {
            player = new ConsoleHumanPlayer(scanner);
        }

        GameController controller = new GameController(dictionary, attemptLimit, rules, board, player, view);
        controller.run();
    }
}
