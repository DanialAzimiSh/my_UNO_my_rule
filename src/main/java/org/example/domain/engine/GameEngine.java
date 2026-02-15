package org.example.domain.engine;

import java.util.List;

public interface GameEngine {
    void initGame();

    void startGame();

    void beforeTurn();

    void inTurn();

    void afterTurn();

    GameResult getResult();

    GameState getState();

    List<GameState> gameHistory();
}
