package org.example.domain.elements.card;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.domain.elements.OnTopCard;
import org.example.domain.engine.TurnContext;

@AllArgsConstructor
@Getter
public abstract class Card {

    protected CardColor color;
    protected String symbol;

    public abstract boolean canBePlayedOn(OnTopCard top);

    public abstract void applyEffect(TurnContext context);

    public abstract int scoreValue();

    @Override
    public String toString() {
        return symbol + " " + color;
    }

    ;

}
