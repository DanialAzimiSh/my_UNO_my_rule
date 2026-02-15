package org.example.domain.elements;

import org.example.domain.elements.card.Card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.function.Supplier;

public class HybridRefillStrategy implements DeckRefillStrategy {
    private final Supplier<List<Card>> freshSupplier;
    private final int minSize;

    public HybridRefillStrategy(Supplier<List<Card>> freshSupplier, int minSize) {
        this.freshSupplier = freshSupplier;
        this.minSize = minSize;
    }

    @Override
    public void refill(Queue<Card> deck, Queue<Card> discardPile) {
        if (!discardPile.isEmpty()) {
            List<Card> temp = new ArrayList<>(discardPile);
            Collections.shuffle(temp);
            deck.addAll(temp);
            discardPile.clear();
        }

        if (deck.size() < minSize) {
            deck.addAll(freshSupplier.get());
        }
    }
}
