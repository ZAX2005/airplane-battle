package com.itzax.obj;

import com.itzax.GameWin;
import com.itzax.untils.GameUntils;

import javax.swing.*;
import java.awt.*;

public class LittleBoss1 extends GameObj{
    //小Boss的血量
    int health=30;
    int health2=health;

    public LittleBoss1() {
    }

    public LittleBoss1(Image img, int width, int height, int x, int y, double speed, GameWin frame) {
        super(img, width, height, x, y, speed, frame);
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        if (health > 0) {
            // 血量条背景
            g.setColor(Color.RED);
            g.fillRect(this.x, this.y - 10,  170,8); // 240是Boss的宽度

            // 当前血量
            g.setColor(Color.GREEN);
            int healthWidth = (int) (170 * ((double) health / health2));
            g.fillRect(this.x, this.y - 10, healthWidth, 8);

            // 血量文本
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 12));
            g.drawString("Boss: " + health, this.x + 10, this.y - 2);
        }


        //小Boss的运动
        if (y<150){
            y+=2;
        }else {
            x+=speed;
            if (x>400||x<10){
                speed=-speed;
            }
        }
        for (ShellObj shellObj : GameUntils.shellObjList) {
            //我方子弹遍历判断
            //如果小Boss矩阵与我方子弹碰撞&&生命值大于0
            if (this.getRec().intersects(shellObj.getRec())&&health>0) {
                //碰撞后出现爆炸动画
                ExplodeObj explodeObj=new ExplodeObj(shellObj.getX(),shellObj.getY()-80);
                GameUntils.explodeObjList.add(explodeObj);
                GameUntils.removeList.add(explodeObj);


                shellObj.setX(-100);
                shellObj.setY(-100);

                GameUntils.removeList.add(shellObj);//删掉我方子弹

                health--; //小Boss扣血
            } else if (this.getRec().intersects(shellObj.getRec())&&health<=0) {
                //碰撞后出现爆炸动画
                ExplodeObj explodeObj=new ExplodeObj(shellObj.getX(),shellObj.getY()-80);
                GameUntils.explodeObjList.add(explodeObj);
                GameUntils.removeList.add(explodeObj);

                //当敌方小Boss被击毁出现补给包
                BossGiftObj bossgiftObj = new BossGiftObj(this.x, this.y);
                GameUntils.bossgiftObjList.add(bossgiftObj);
                GameUntils.gameObjList.addAll(GameUntils.bossgiftObjList);


                shellObj.setX(-100);
                shellObj.setY(-100);

                GameUntils.removeList.add(this);//移除小Boss

                GameWin.score+=10;//得分加10

            }

        }
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
