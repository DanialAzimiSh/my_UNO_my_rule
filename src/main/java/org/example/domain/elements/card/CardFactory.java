package org.example.domain.elements.card;

import org.example.domain.elements.card.impl.*;

import java.util.ArrayList;
import java.util.List;

public class CardFactory {
    public static List<Card> createStandardDeck() {

        List<Card> cards = new ArrayList<>();

        for (CardColor color : CardColor.values()) {
            if (color == CardColor.WILD) continue;

            cards.add(new NumberCard(color, 0));

            for (int i = 1; i <= 9; i++) {
                cards.add(new NumberCard(color, i));
                cards.add(new NumberCard(color, i));
            }

            cards.add(new SkipCard(color));
            cards.add(new SkipCard(color));

            cards.add(new ReverseCard(color));
            cards.add(new ReverseCard(color));

            cards.add(new DrawTwoCard(color));
            cards.add(new DrawTwoCard(color));
        }

        for (int i = 0; i < 4; i++) {
            cards.add(new WildDrawFourCard());
        }

        return cards;
    }
}
