package org.example.domain.engine;

public interface GameEngine {
    void initGame();

    void startGame();

    void nextTurn();

    boolean isGameOver();

    GameResult getResult();

    GameState getState();
}
