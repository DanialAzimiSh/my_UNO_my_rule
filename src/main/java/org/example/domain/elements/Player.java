package org.example.domain.elements;

import lombok.Data;
import org.example.domain.elements.card.Card;
import org.example.domain.engine.GameState;
import org.example.domain.engine.PlayerMove;

import java.util.ArrayList;
import java.util.List;

@Data
public abstract class Player {
    protected String name;
    protected List<Card> hand = new ArrayList<>();

    public Player(String name) {
        this.name = name;
    }

    public abstract PlayerMove playTurn(GameState state);

    public void draw(List<Card> card) {
        hand.addAll(card);
    }

    public boolean hasWon() {
        return hand.isEmpty();
    }

}
