package org.example;

import org.example.domain.bot.LittleBetterThanDumbestBot;
import org.example.domain.elements.Player;
import org.example.domain.engine.GameBoard;
import org.example.domain.gui.ConsoleRenderer;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Player bot1 = new LittleBetterThanDumbestBot("BOT-1");
        Player bot2 = new LittleBetterThanDumbestBot("BOT-2");
        Player bot3 = new LittleBetterThanDumbestBot("BOT-3");
        Player bot4 = new LittleBetterThanDumbestBot("BOT-4");

        GameBoard engine = new GameBoard(
                List.of(bot1, bot2, bot3, bot4)
        );
        engine.initGame();

        ConsoleRenderer renderer = new ConsoleRenderer();
        while (engine.getWinner() == null) {
            engine.beforeTurn();
            engine.inTurn();
            engine.afterTurn();
            renderer.render(engine.getState());
        }


        System.out.println("Winner: " +
                engine.getResult().getWinner().getName());
    }
}