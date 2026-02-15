package org.example.domain.engine;

import lombok.Getter;

@Getter
//TODO this Class should convert to interface and each Context do unique ACT
public class TurnContext {

    protected boolean skipNext;
    protected int drawCount;
    protected boolean reverse;

    public TurnContext() {
        reset();
    }

    public void skipNext() {
        this.skipNext = true;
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
