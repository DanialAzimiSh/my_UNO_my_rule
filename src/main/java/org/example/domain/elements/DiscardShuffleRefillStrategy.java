package org.example.domain.elements;

import org.example.domain.elements.card.Card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

public class DiscardShuffleRefillStrategy implements DeckRefillStrategy {

    @Override
    public void refill(Queue<Card> deck, Queue<Card> discardPile) {
        if (discardPile.isEmpty()) return;

        List<Card> shuffled = new ArrayList<>(discardPile);
        Collections.shuffle(shuffled);

        deck.addAll(shuffled);
        discardPile.clear();
    }
}
