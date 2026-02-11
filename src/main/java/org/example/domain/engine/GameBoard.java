package org.example.domain.engine;

import lombok.Data;
import org.example.domain.elements.Deck;
import org.example.domain.elements.Direction;
import org.example.domain.elements.OnTopCard;
import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.elements.card.CardColor;

import java.time.Instant;
import java.util.List;

@Data
public class GameBoard implements GameEngine {

    private Instant startTime = Instant.now();
    private Deck deck = new Deck();
    private List<Player> players;
    private int currentIndex = 0;
    private OnTopCard topCard = new OnTopCard();
    private TurnContext turnContext = new TurnContext();
    private boolean gameOver = false;
    private Direction direction = Direction.CLOCKWISE;
    private Player winner;

    public GameBoard(List<Player> players) {
        this.players = players;
    }

    @Override
    public void initGame() {
        topCard.newTopCard(deck.draw(1).getFirst());
        for (Player p : players) {
            p.draw(deck.draw(7));
        }
    }

    @Override
    public void startGame() {
        while (!isGameOver()) {
            nextTurn();
        }
    }

    //TODO Logic was Broken.
    //I should ReBuild NextTurn .
    //should Attention To Card Introduction and Effect and Number OF Player Because Flow Was different.
    //I Should ReBuild Flow of TurnContext.
    //Maybe Should separate 2V2 And 2 Player And More than 2 Player .
    //Flow of Skipping and Draw was Important
    //Each Board should have Own Card Factory and Own Deck Behavior(I Mean how fill Deck)
    @Override
    public void nextTurn() {

        Player current = players.get(currentIndex);
        if (turnContext.getDrawCount() > 0) {
            forceDraw(current);
            advanceTurn(true);
            return;
        }

        PlayerMove move = current.playTurn(getState());

        if (move.isDraw()) {
            handleDraw(current);
            advanceTurn(true);
            return;
        }

        Card card = move.getCard();

        if (!card.canBePlayedOn(topCard)) {
            current.draw(deck.draw(1));
            advanceTurn(false);
            return;
        }

        playCard(current, card, move);

        card.applyEffect(turnContext, current);

        resolveTurnContext();

        if (current.getHand().isEmpty()) {
            gameOver = true;
            winner = current;
        }
    }

    private void forceDraw(Player player) {
        int count = turnContext.getDrawCount();
        player.draw(deck.draw(count));

        turnContext.reset();
    }

    private void handleDraw(Player player) {
        int count = turnContext.drawCount > 0 ? turnContext.drawCount : 1;
        player.draw(deck.draw(count));

        turnContext.drawCount = 0;
        turnContext.skipNext(true);
    }

    private void playCard(Player player, Card card, PlayerMove move) {

        if (card.getColor() == CardColor.WILD) {
            topCard.newTopCard(card, move.getPickedColor());
        } else {
            topCard.newTopCard(card);
        }

        player.getHand().remove(card);
        deck.discard(card);
    }

    private void resolveTurnContext() {

        if (turnContext.reverse) {
            if (players.size() == 2) {
                turnContext.skipNext(true);
            } else {
                direction = direction == Direction.CLOCKWISE
                        ? Direction.COUNTER_CLOCKWISE
                        : Direction.CLOCKWISE;
            }
            turnContext.reverse = false;
        }

        advanceTurn(turnContext.skipNext);
        turnContext.skipNext = false;
    }

    private void advanceTurn(boolean skipNext) {
        int steps = skipNext ? 2 : 1;
        for (int i = 0; i < steps; i++) {
            currentIndex = nextPlayer();
        }
    }

    private int nextPlayer() {
        int step = direction == Direction.CLOCKWISE ? 1 : -1;
        return (currentIndex + step + players.size()) % players.size();
    }

    @Override
    public boolean isGameOver() {
        return gameOver;
    }

    @Override
    public GameResult getResult() {
        return new GameResult(
                winner,
                1000,
                Instant.now().toEpochMilli() - startTime.toEpochMilli(),
                getState());
    }

    @Override
    public GameState getState() {
        return new GameState(
                players.get(currentIndex),
                topCard,
                players,
                direction,
                startTime
        );
    }
}
