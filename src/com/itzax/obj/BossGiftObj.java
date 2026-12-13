package com.itzax.obj;

import com.itzax.untils.GameUntils;

import java.awt.*;

public class BossGiftObj extends GameObj{
    public BossGiftObj() {
    }

    public BossGiftObj(int x, int y) {
        super(x, y);
    }

    @Override
    public void paintSelf(Graphics g) {
        y+=6;
        super.img= GameUntils.bossgiftImg;
        super.width=64;
        super.height=62;
        super.paintSelf(g);
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
