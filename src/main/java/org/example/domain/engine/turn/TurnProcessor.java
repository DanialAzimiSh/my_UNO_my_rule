package org.example.domain.engine.turn;

import lombok.Data;
import org.example.domain.elements.Deck;
import org.example.domain.elements.Direction;
import org.example.domain.elements.OnTopCard;
import org.example.domain.elements.Player;
import org.example.domain.engine.GameState;
import org.example.domain.engine.TurnContext;

import java.util.List;

public interface TurnProcessor<T extends TurnContext> {

     Player currentPlayer();
     void processTurn(List<GameState> history,OnTopCard topCard, T context);


}
