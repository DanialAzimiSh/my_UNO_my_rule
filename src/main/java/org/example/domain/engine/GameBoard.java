package org.example.domain.engine;

import lombok.Data;

import java.util.List;

@Data
public class GameBoard implements GameEngine {

    @Override
    public void initGame() {
        //Ready Deck
        //Ready Card
    }

    @Override
    public void startGame() {
        //choose player
        beforeTurn();
        inTurn();
        afterTurn();
        //move to next player
    }

    @Override
    public void beforeTurn() {
        // cards can choose effect of him self in before of turn
    }

    @Override
    public void inTurn() {
        //card effect in turn
    }

    @Override
    public void afterTurn() {
        //card effect after turn
    }

    @Override
    public GameResult getResult() {
        //status when game end
        return null;
    }

    @Override
    public GameState getState() {
        // game status
        return null;
    }

    @Override
    public List<GameState> gameHistory() {
//        move history
        return List.of();
    }
}
