package org.example.domain.bot;

import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;
import org.example.domain.engine.GameState;
import org.example.domain.engine.PlayerMove;

import java.util.List;
import java.util.Scanner;

public class HumanConsolePlayer extends Player {
    public HumanConsolePlayer(String name) {
        super(name);
    }

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public PlayerMove playTurn(GameState state) {
        List<Card> playable = hand.stream()
                .filter(c -> c.canBePlayedOn(state.getTopCard()))
                .toList();

        while (true) {
            printHand(playable);

            System.out.print("Choose card index or (d)raw: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("d")) {
                return PlayerMove.draw();
            }

            try {
                int index = Integer.parseInt(input);
                Card chosen = hand.get(index);

                if (!chosen.canBePlayedOn(state.getTopCard())) {
                    System.out.println("❌ You can't play this card.");
                    continue;
                }

                if (chosen.getColor() == CardColor.WILD) {
                    CardColor picked = askForColor();
                    return PlayerMove.playWild(chosen, picked);
                }

                return PlayerMove.play(chosen);

            } catch (Exception e) {
                System.out.println("❌ Invalid input.");
            }
        }
    }

    private void printHand(List<Card> playable) {
        System.out.println("\nYour hand:");
        for (int i = 0; i < hand.size(); i++) {
            Card c = hand.get(i);
            boolean canPlay = playable.contains(c);
            System.out.printf(
                    "[%d] %s %s%n",
                    i,
                    c,
                    canPlay ? "✓" : "✗"
            );
        }
    }

    private CardColor askForColor() {
        while (true) {
            System.out.print("Pick color (r/g/b/y): ");
            String c = scanner.nextLine().trim().toLowerCase();

            return switch (c) {
                case "r" -> CardColor.RED;
                case "g" -> CardColor.GREEN;
                case "b" -> CardColor.BLUE;
                case "y" -> CardColor.YELLOW;
                default -> null;
            };
        }
    }
}
