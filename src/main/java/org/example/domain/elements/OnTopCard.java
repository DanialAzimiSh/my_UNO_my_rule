package org.example.domain.elements;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OnTopCard {

    private Card card;
    private CardColor topCardColor;

    public void newTopCard(Card card) {
        if (card.getColor()==CardColor.WILD){
            throw new IllegalStateException("You should pick color when card was WILD");
        }
        this.card = card ;
        this.topCardColor = card.getColor();
    }

    public void newTopCard(Card card, CardColor cardColor) {
        this.topCardColor = cardColor;
        this.card = card;
    }

    @Override
    public String toString() {
        return "OnTopCard: " +
                "card=" + card +
                ", topCardColor=" + topCardColor;
    }
}
