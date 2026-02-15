package org.example.domain.elements.card.impl;

import org.example.domain.elements.OnTopCard;
import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;
import org.example.domain.engine.TurnContext;

public class WildDrawFourCard extends Card {

    public WildDrawFourCard() {
        super(CardColor.WILD, "+4");
    }

    @Override
    public boolean canBePlayedOn(OnTopCard top) {
        return true;
    }

    @Override
    public void applyEffect(TurnContext context) {
        context.addDraw(4);
    }

    @Override
    public int scoreValue() {
        return 25;
    }
}
