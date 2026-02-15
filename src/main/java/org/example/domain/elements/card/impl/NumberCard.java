package org.example.domain.elements.card.impl;

import lombok.Getter;
import org.example.domain.elements.OnTopCard;
import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;
import org.example.domain.engine.TurnContext;

@Getter
public class NumberCard extends Card {

    private final int number;

    public NumberCard(CardColor color, Integer number) {
        super(color, number.toString());
        this.number = number;
    }

    @Override
    public boolean canBePlayedOn(OnTopCard top) {
        boolean numberCondition = false;
         boolean colorCondition = top.getTopCardColor() == color ;
         if (top.getCard() instanceof NumberCard numberCard) {
             numberCondition = numberCard.getNumber() == number;
         }
         return colorCondition || numberCondition;
    }

    @Override
    public void applyEffect(TurnContext context) {

    }

    @Override
    public int scoreValue() {
        return 5;
    }
}
