package org.example.domain.engine.turn;

import org.example.domain.elements.Deck;
import org.example.domain.elements.Direction;
import org.example.domain.elements.OnTopCard;
import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.engine.GameState;
import org.example.domain.engine.PlayerMove;
import org.example.domain.engine.TurnContext;

import java.util.List;

public class NormalTurnProcessorImpl implements TurnProcessor<TurnContext> {

    private final Deck deck;
    private final List<Player> players;
    private Direction direction = Direction.CLOCKWISE;
    private int currentIndex = 0;

    public NormalTurnProcessorImpl(Deck deck, List<Player> players) {
        this.deck = deck;
        this.players = players;
    }

    @Override
    public Player currentPlayer() {
        return players.get(currentIndex);
    }

    @Override
    public void processTurn(List<GameState> history, OnTopCard topCard, TurnContext context) {

        Player player = currentPlayer();

        // 1️⃣ اگر pendingDraw داریم
        if (context.getDrawCount() > 0) {
            player.draw(deck.draw(context.getDrawCount()));
            context.reset();
            advance(true);
            return;
        }

        // TODO WE should use History and give throw History in his or her or it face
        PlayerMove move = player.playTurn(history.getLast());

        if (move.isDraw()) {
            player.draw(deck.draw(1));
            context.skipNext();
            advance(true);
            return;
        }

        Card card = move.getCard();

        if (!card.canBePlayedOn(topCard)) {
            player.draw(deck.draw(1));
            advance(false);
            return;
        }

        topCard.set(card, move.getPickedColor());
        player.getHand().remove(card);
        deck.discard(card);

        card.applyEffect(context);

        resolveContext(context);
    }

    private void resolveContext(TurnContext context) {

        if (context.isReverse()) {
            if (players.size() == 2) {
                context.skipNext();
            } else {
                direction = direction == Direction.CLOCKWISE ? Direction.COUNTER_CLOCKWISE : Direction.CLOCKWISE;
            }
        }

        advance(context.isSkipNext());
        context.reset();
    }

    private void advance(boolean skip) {
        int steps = skip ? 2 : 1;
        for (int i = 0; i < steps; i++) {
            currentIndex = nextIndex();
        }
    }

    private int nextIndex() {
        int step = direction == Direction.CLOCKWISE ? 1 : -1;
        return (currentIndex + step + players.size()) % players.size();
    }
}
