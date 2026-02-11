package org.example.domain.gui;

import org.example.domain.bot.HumanConsolePlayer;
import org.example.domain.elements.Player;
import org.example.domain.engine.GameState;

public class ConsoleRenderer {
    public void render(GameState state) {

        System.out.println("\n==============================");
        System.out.println("Top Card: " + state.getTopCard());
        System.out.println("Direction: " + state.getDirection());
        System.out.println("Current Player: " + state.getCurrentPlayer().getName());
        System.out.println("------------------------------");

        for (Player p : state.getPlayers()) {
            if (p instanceof HumanConsolePlayer) {
                System.out.println(p.getName() + " | cards: " + p.getHand());
            } else {
                System.out.println(p.getName() + " | cards: " + p.getHand().size());
            }
        }

        System.out.println("==============================");
    }
}
