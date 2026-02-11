package org.example.domain.elements;

import org.example.domain.elements.card.Card;

import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.function.Supplier;

public class FreshCardRefillStrategy implements DeckRefillStrategy {
    private final Supplier<List<Card>> cardSupplier;

    public FreshCardRefillStrategy(Supplier<List<Card>> cardSupplier) {
        this.cardSupplier = cardSupplier;
    }

    @Override
    public void refill(Queue<Card> deck, Queue<Card> discardPile) {
        List<Card> newCards = cardSupplier.get();
        Collections.shuffle(newCards);
        deck.addAll(newCards);
    }
}
