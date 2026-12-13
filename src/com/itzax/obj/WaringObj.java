package com.itzax.obj;

import com.itzax.GameWin;

import java.awt.*;

public class WaringObj extends GameObj{
    public WaringObj() {
    }

    public WaringObj(Image img, int width, int height, int x, int y, double speed, GameWin frame) {
        super(img, width, height, x, y, speed, frame);
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
    }
}
