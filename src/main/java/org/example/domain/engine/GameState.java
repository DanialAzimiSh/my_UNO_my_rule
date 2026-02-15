package org.example.domain.engine;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.domain.elements.Direction;
import org.example.domain.elements.OnTopCard;
import org.example.domain.elements.Player;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameState {
    private Player currentPlayer;
    private OnTopCard topCard;
    private List<Player> players;
    private Direction direction;
    private Instant startTime;
}
