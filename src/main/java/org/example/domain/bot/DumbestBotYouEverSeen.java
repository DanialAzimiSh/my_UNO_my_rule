package org.example.domain.bot;


import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;
import org.example.domain.engine.GameState;
import org.example.domain.engine.PlayerMove;

public class DumbestBotYouEverSeen extends Player {

    public DumbestBotYouEverSeen(String name) {
        super(name);
    }

    @Override
    public PlayerMove playTurn(GameState state) {

        for (Card card : hand) {
            if (card.canBePlayedOn(state.getTopCard())) {
                if (card.getColor().equals(CardColor.WILD)) {
                    return PlayerMove.playWild(card, CardColor.YELLOW);
                } else
                    return PlayerMove.play(card);
            }
        }
        return PlayerMove.draw();
    }
}
