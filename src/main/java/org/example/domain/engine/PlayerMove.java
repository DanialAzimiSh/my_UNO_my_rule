package org.example.domain.engine;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlayerMove {

    private Card card;
    private CardColor pickedColor;

    public static PlayerMove draw() {
        return new PlayerMove(null, null);
    }

    public static PlayerMove play(Card card) {
        return new PlayerMove(card, null);
    }

    public static PlayerMove playWild(Card card, CardColor pickedColor) {
        return new PlayerMove(card, pickedColor);
    }

    public boolean isDraw() {
        return card == null;
    }
}
