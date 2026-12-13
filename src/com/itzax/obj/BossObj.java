package com.itzax.obj;

import com.itzax.GameWin;
import com.itzax.untils.GameUntils;

import java.awt.*;

public class BossObj extends GameObj{

    int health=100;
    int health2=health;

    public BossObj() {
    }

    public BossObj(Image img, int x, int y, double speed) {
        super(img, x, y, speed);
    }

    public BossObj(Image img, int width, int height, int x, int y, double speed, GameWin frame) {
        super(img, width, height, x, y, speed, frame);
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        if (health > 0) {
            // 血量条背景
            g.setColor(Color.RED);
            g.fillRect(this.x, this.y - 10,  240,8); // 240是Boss的宽度

            // 当前血量
            g.setColor(Color.GREEN);
            int healthWidth = (int) (240 * ((double) health / health2));
            g.fillRect(this.x, this.y - 10, healthWidth, 8);

            // 血量文本
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 12));
            g.drawString("Boss: " + health, this.x + 10, this.y - 2);
           }
        if (y<40){
            y+=speed;
        }else{
            x+=speed;
            if (x<0||x>360){
                speed=-speed;
            }
        }

        for (ShellObj shellObj : GameUntils.shellObjList) {
            //我方子弹遍历判断
                        //如果Boss矩阵与我方子弹碰撞&&生命值大于0
            if (this.getRec().intersects(shellObj.getRec())&&health>0) {
                //碰撞后出现爆炸动画
                ExplodeObj explodeObj=new ExplodeObj(shellObj.getX(),shellObj.getY()-100);
                GameUntils.explodeObjList.add(explodeObj);
                GameUntils.removeList.add(explodeObj);


                shellObj.setX(-100);
                shellObj.setY(-100);

                GameUntils.removeList.add(shellObj);//删掉我方子弹

                health--; //Boss扣血
            } else if (this.getRec().intersects(shellObj.getRec())&&health<=0) {
                shellObj.setX(-100);
                shellObj.setY(-100);

                GameUntils.removeList.add(this);//移除Boss

                GameWin.score+=20;//得分加10
                GameWin.state=4;
            }

        }
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
