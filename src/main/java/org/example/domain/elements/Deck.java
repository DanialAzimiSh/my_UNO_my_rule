package org.example.domain.elements;

import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;
import org.example.domain.elements.card.CardFactory;

import java.util.*;


public class Deck {

    private final Queue<Card> drawPile = new ArrayDeque<>();
    private final Queue<Card> discardPile = new ArrayDeque<>();
    private final DeckRefillStrategy refillStrategy =
            new DiscardShuffleRefillStrategy();

    public Deck() {
        initDeck();
    }

    public void initDeck() {
        List<Card> temp = CardFactory.createStandardDeck();
        Collections.shuffle(temp);

        drawPile.clear();
        discardPile.clear();
        drawPile.addAll(temp);

        // first card cannot be wild
        while (drawPile.peek().getColor() == CardColor.WILD) {
            drawPile.add(drawPile.poll());
        }
    }

    public List<Card> draw(int count) {
        List<Card> result = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            if (drawPile.isEmpty()) {
                refillStrategy.refill(drawPile, discardPile);
            }
            result.add(drawPile.poll());
        }
        return result;
    }

    public void discard(Card card) {
        discardPile.add(card);
    }
}
