package org.example.domain.elements.card.impl;

import org.example.domain.elements.OnTopCard;
import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;
import org.example.domain.engine.TurnContext;

public class SkipCard extends Card {

    public SkipCard(CardColor color) {
        super(color, "⊝");
    }

    @Override
    public boolean canBePlayedOn(OnTopCard top) {
        boolean colorCondition = top.getTopCardColor() == color;
        boolean skipCondition = top.getCard() instanceof SkipCard;
        return colorCondition || skipCondition;
    }

    @Override
    public void applyEffect(TurnContext context) {
        context.skipNext(true);
    }

    @Override
    public int scoreValue() {
        return 10;
    }
}
