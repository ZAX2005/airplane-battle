package com.itzax.obj;

import com.itzax.untils.GameUntils;

import java.awt.*;

public class GiftObj extends GameObj{
    public GiftObj() {
    }

    public GiftObj(int x, int y) {
        super(x, y);

    }
    int x1=x;
    int y1=y;
    int speed=2;
    double speed2=1.2;
    int z=0;
    @Override
    public void paintSelf(Graphics g) {
        y+=speed;
        x+=speed2;
        if (y<5||y>740){

           speed=-speed;
           z++;
        }
        if (x<5||x>540){
            speed2=-speed2;
            z++;
        }
        if (z>=10){
            this.x=-100;
            this.y=-100;
            GameUntils.removeList.add(this);
        }

        super.img= GameUntils.giftImg;
        super.width=64;
        super.height=62;
        super.paintSelf(g);
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
