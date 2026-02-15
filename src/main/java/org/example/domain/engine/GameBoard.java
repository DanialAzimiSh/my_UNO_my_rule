package org.example.domain.engine;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.example.domain.elements.Deck;
import org.example.domain.elements.OnTopCard;
import org.example.domain.elements.Player;
import org.example.domain.elements.card.Card;
import org.example.domain.engine.turn.NormalTurnProcessorImpl;
import org.example.domain.engine.turn.TurnProcessor;

import java.util.ArrayList;
import java.util.List;

@Data
public class GameBoard implements GameEngine {

    //TODO multi Impl of deck (interface)
    private final Deck deck = new Deck();
    private final List<Player> players;
    private final TurnContext context = new TurnContext();
    private TurnProcessor<TurnContext> turnProcessor;

    private final OnTopCard topCard = new OnTopCard();
    private final List<GameState> history = new ArrayList<>();

    private Player winner;

    public GameBoard(List<Player> players) {
        if (players.isEmpty() || players.size()>8 ){
            throw new IllegalArgumentException("The list of players must contain at least 8 players");
        }
        turnProcessor = new NormalTurnProcessorImpl(deck,players);
        this.players = players;
    }

    @Override
    public void initGame() {
        topCard.set(deck.draw(1).getFirst(), null);
        players.forEach(p -> p.draw(deck.draw(7)));
    }

    @Override
    public void startGame() {
        while (winner == null) {
            beforeTurn();
            inTurn();
            afterTurn();
        }
    }

    @Override
    public void beforeTurn() {
    }

    @Override
    public void inTurn() {
        turnProcessor.processTurn(history,topCard, context);

    }

    @Override
    public void afterTurn() {
        saveState();
        checkWinner();
    }

    @Override
    public GameResult getResult() {
        return new GameResult(winner, calculateScore(winner),0,getState());
    }

    @Override
    public GameState getState() {
        return new GameState(
                turnProcessor.currentPlayer(),
                topCard,
                players,
                null,
                null
        );
    }

    @Override
    public List<GameState> gameHistory() {
//        move history
        return history;
    }


    private void checkWinner() {
        for (Player p : players) {
            if (p.getHand().isEmpty()) {
                winner = p;
                return;
            }
        }
    }

    private void saveState() {
        history.add(getState());
    }
    private int calculateScore(Player winner) {
        return players.stream()
                .filter(p -> p != winner)
                .flatMap(p -> p.getHand().stream())
                .mapToInt(Card::scoreValue)
                .sum();
    }
}
