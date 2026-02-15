package org.example.domain.elements.card;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.awt.*;

@Getter
@AllArgsConstructor
public enum CardColor {
    RED("Red", "قرمز", Color.RED),
    BLUE("Blue", "آبی", Color.BLUE),
    GREEN("Green", "سبز", Color.GREEN),
    YELLOW("Yellow", "زرد", Color.YELLOW),
    WILD("Wild", "ویژه", Color.BLACK);

    private String name;
    private String persianName;
    private Color color;
}
