package org.example.domain.elements;

import org.example.domain.elements.card.Card;

import java.util.Queue;

public interface DeckRefillStrategy {
    void refill(Queue<Card> deck, Queue<Card> discardPile);
}
