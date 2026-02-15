package org.example.domain.elements.card;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum CardType {
    NUMBER("Number", "عدد"),
    SKIP("Skip", "پرش"),
    REVERSE("Reverse", "برعکس"),
    DRAW_TWO("Draw Two", "دو تا بردار"),
    DRAW_FOUR("Draw Four", "چهار تا بردار"),
    CHANGE("Change", "تغییر");


    private String name;
    private String persianName;
}
