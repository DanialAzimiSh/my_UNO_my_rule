package org.example.domain.bot;

import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;
import org.example.domain.engine.GameState;
import org.example.domain.engine.PlayerMove;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LittleBetterThanDumbestBot extends Player {
    public LittleBetterThanDumbestBot(String name) {
        super(name);
    }

    @Override
    public PlayerMove playTurn(GameState state) {

        List<Card> playableCards = hand.stream()
                .filter(card -> card.canBePlayedOn(state.getTopCard()))
                .toList();

        if (playableCards.isEmpty()) {
            return PlayerMove.draw();
        }

        Map<CardColor, Long> colorCount =
                hand.stream()
                        .filter(c -> c.getColor() != CardColor.WILD)
                        .collect(Collectors.groupingBy(
                                Card::getColor,
                                Collectors.counting()
                        ));

        CardColor dominantColor = colorCount.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(CardColor.RED);

        for (Card card : playableCards) {

            if (card.getColor() == CardColor.WILD) {
                return PlayerMove.playWild(card, dominantColor);
            }

            if (card.getColor() == dominantColor) {
                return PlayerMove.play(card);
            }
        }

        Card fallback = playableCards.getFirst();
        if (fallback.getColor() == CardColor.WILD) {
            return PlayerMove.playWild(fallback, dominantColor);
        }
        return PlayerMove.play(fallback);
    }
}
