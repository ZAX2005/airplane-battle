package com.itzax.obj;

import com.itzax.GameWin;
import com.itzax.untils.GameUntils;

import java.awt.*;

public class Enemy1Obj extends GameObj{
    public Enemy1Obj() {
    }

    public Enemy1Obj(Image img, int x, int y, double speed) {
        super(img, x, y, speed);
    }

    public Enemy1Obj(Image img, int width, int height, int x, int y, double speed, GameWin frame) {
        super(img, width, height, x, y, speed, frame);
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        y+=speed;
        for (ShellObj shellObj : GameUntils.shellObjList) {
            if (this.getRec().intersects(shellObj.getRec())) {
                //碰撞后出现爆炸动画
                ExplodeObj explodeObj=new ExplodeObj(x,y);
                GameUntils.explodeObjList.add(explodeObj);
                GameUntils.removeList.add(explodeObj);

                //子弹撞击后移除视窗之外
                shellObj.x=-200;
                shellObj.y=-200;
                //敌机移除视窗之外
                this.x=-100;
                this.y=-100;

                GameUntils.removeList.add(shellObj);
                GameUntils.removeList.add(this);
                GameWin.score+=1;
            }
        }

    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
