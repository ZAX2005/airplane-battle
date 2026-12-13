package com.itzax.obj;

import com.itzax.GameWin;
import com.itzax.untils.GameUntils;

import java.awt.*;

public class Enemy2Odj extends GameObj{
    int health=2;
    public Enemy2Odj() {
    }

    public Enemy2Odj(Image img, int width, int height, int x, int y, double speed, GameWin frame) {
        super(img, width, height, x, y, speed, frame);
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        y+=speed;

    for (ShellObj shellObj : GameUntils.shellObjList) {
        if (this.getRec().intersects(shellObj.getRec())&&health<=0) {
            //碰撞后出现爆炸动画
            ExplodeObj explodeObj=new ExplodeObj(x,y);
            GameUntils.explodeObjList.add(explodeObj);
            GameUntils.removeList.add(explodeObj);


            //当敌方大飞机被击毁出现补给包
            if (GameUntils.giftObjList.size()<1){
                GiftObj giftObj = new GiftObj(this.x, this.y);
                GameUntils.giftObjList.add(giftObj);
                GameUntils.gameObjList.addAll(GameUntils.giftObjList);
            }
//            else if (GameUntils.giftObjList.size()>1) {
//                GameUntils.removeList.add(GameUntils.giftObjList.get(0));
//            }


            //敌机移除视窗之外
            this.x=-100;
            this.y=-100;

            GameUntils.removeList.add(shellObj);
            GameUntils.removeList.add(this);
            GameWin.score+=3;
        }
        else if(health>0&&this.getRec().intersects(shellObj.getRec())) {
            //碰撞后出现爆炸动画
            ExplodeObj explodeObj=new ExplodeObj(x,y);
            GameUntils.explodeObjList.add(explodeObj);
            GameUntils.removeList.add(explodeObj);
            //子弹撞击后移除视窗之外
            shellObj.x=-300;
            shellObj.y=-300;
            health--;
        }
    }
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
