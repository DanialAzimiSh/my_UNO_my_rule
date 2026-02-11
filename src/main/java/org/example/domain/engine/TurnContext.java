package org.example.domain.engine;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class TurnContext {

    protected boolean skipNext;
    protected int drawCount;
    protected boolean reverse;

    public void skipNext(boolean value) {
        this.skipNext = value;
    }

    public void addDraw(int value) {
        this.drawCount += value;
    }

    public void reverse() {
        this.reverse = true;
    }

    public void reset() {
        skipNext = false;
        drawCount = 0;
        reverse = false;
    }
}
