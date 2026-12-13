package com.itzax.obj;

import com.itzax.GameWin;
import com.itzax.untils.GameUntils;

import java.awt.*;

public class LittleBoss1Bullet extends GameObj{
    public LittleBoss1Bullet() {
    }

    public LittleBoss1Bullet(Image img, int width, int height, int x, int y, double speed, GameWin frame) {
        super(img, width, height, x, y, speed, frame);
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        //实现追踪功能
        this.y+=speed;
        this.x-=(this.x- GameUntils.gameObjList.get(GameWin.planeindex).getX())/40;

    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
