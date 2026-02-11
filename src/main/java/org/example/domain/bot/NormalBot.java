package org.example.domain.bot;

import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;
import org.example.domain.elements.card.impl.DrawTwoCard;
import org.example.domain.elements.card.impl.ReverseCard;
import org.example.domain.elements.card.impl.SkipCard;
import org.example.domain.elements.card.impl.WildDrawFourCard;
import org.example.domain.engine.GameState;
import org.example.domain.engine.PlayerMove;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class NormalBot extends Player {
    public NormalBot(String name) {
        super(name);
    }

    @Override
    public PlayerMove playTurn(GameState state) {

        List<Card> playable = hand.stream()
                .filter(c -> c.canBePlayedOn(state.getTopCard()))
                .toList();

        if (playable.isEmpty()) {
            return PlayerMove.draw();
        }

        for (Card c : playable) {
            if (c instanceof DrawTwoCard || c instanceof WildDrawFourCard) {
                return playCard(c);
            }
        }

        for (Card c : playable) {
            if (c instanceof SkipCard || c instanceof ReverseCard) {
                return playCard(c);
            }
        }

        CardColor dominant = dominantColor();

        for (Card c : playable) {
            if (c.getColor() == dominant) {
                return playCard(c);
            }
        }

        return playCard(playable.getFirst());
    }

    private PlayerMove playCard(Card card) {
        if (card.getColor() == CardColor.WILD) {
            return PlayerMove.playWild(card, dominantColor());
        }
        return PlayerMove.play(card);
    }

    private CardColor dominantColor() {
        return hand.stream()
                .filter(c -> c.getColor() != CardColor.WILD)
                .collect(Collectors.groupingBy(
                        Card::getColor,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(CardColor.RED);
    }
}
