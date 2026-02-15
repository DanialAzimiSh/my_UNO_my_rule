package org.example.domain.elements.card.impl;

import org.example.domain.elements.OnTopCard;
import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;
import org.example.domain.engine.TurnContext;

public class DrawTwoCard extends Card {
    public DrawTwoCard(CardColor color) {
        super(color, "+2" );
    }

    @Override
    public boolean canBePlayedOn(OnTopCard top) {
        return top.getCard() instanceof DrawTwoCard
                || top.getTopCardColor() == this.getColor();
    }

    @Override
    public void applyEffect(TurnContext context) {
        context.addDraw(2);
    }

    @Override
    public int scoreValue() {
        return 20;
    }
}
