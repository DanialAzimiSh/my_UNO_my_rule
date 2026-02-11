package org.example.domain.engine;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.domain.elements.Player;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameResult {
    private Player winner;
    private int score;
    private long gameDuration;
    private GameState state;
}
