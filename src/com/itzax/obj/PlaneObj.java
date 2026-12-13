package com.itzax.obj;

import com.itzax.GameWin;
import com.itzax.untils.GameUntils;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.List;

public class PlaneObj extends GameObj{

    //我方飞机血量
    public static int health = 50;

    //记录捡到补给包的数量
    public static int giftCount = 1;

    //记录捡到小Boss补给包的数量
    public static int bossGiftCount = 0;

    public PlaneObj() {
    }

    public PlaneObj(Image img, int x, int y, double speed) {
        super(img, x, y, speed);
    }

    public PlaneObj(Image img, int width, int height, int x, int y, double speed, GameWin frame) {
        super(img, width, height, x, y, speed, frame);
        this.frame.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                //鼠标中心位移到图片中心
                PlaneObj.super.x=e.getX() - 19;
                PlaneObj.super.y=e.getY() - 20;
            }
        });
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);

        //我方飞机与敌方飞机碰撞
        for (Enemy1Obj enemy1Obj : GameUntils.enemy1ObjList) {
            //将所有敌机遍历
            if (this.getRec().intersects(enemy1Obj.getRec())){
                //碰撞后出现爆炸动画
                ExplodeObj explodeObj=new ExplodeObj(x,y);
                GameUntils.explodeObjList.add(explodeObj);
                GameUntils.removeList.add(explodeObj);


                //碰撞后把敌机尸体移除视窗之外
                enemy1Obj.x=-100;
                enemy1Obj.y=-100;

                GameUntils.removeList.add(enemy1Obj);//移除敌机
//                GameUntils.removeList.add(this);
//                GameWin.state=3;//游戏状态变成“3”
                health--;
                if(health==0){
                    GameWin.state=3;//游戏状态变成“3”
                }
            }
        }

        //我方飞机与敌方大飞机碰撞
        for (Enemy2Odj enemy2Obj : GameUntils.enemy2OdjList) {
            //将所有敌机遍历
            if (this.getRec().intersects(enemy2Obj.getRec())){
                //碰撞后出现爆炸动画
                ExplodeObj explodeObj=new ExplodeObj(x,y);
                GameUntils.explodeObjList.add(explodeObj);
                GameUntils.removeList.add(explodeObj);

                //碰撞后大飞机生命值为0时把敌机尸体移除视窗之外
                enemy2Obj.x=-800;
                enemy2Obj.y=-800;
                GameUntils.removeList.add(enemy2Obj);//移除敌机
                health--;
                if(health==0){
                    GameWin.state=3;//游戏状态变成“3”
                }
            }
        }


        //我方飞机与Boss子弹碰撞
        for (BossBullet bossBullet : GameUntils.bossBulletList) {
            //遍历所有Boss子弹
            if (this.getRec().intersects(bossBullet.getRec())){
                //碰撞后出现爆炸动画
                ExplodeObj explodeObj=new ExplodeObj(x,y);
                GameUntils.explodeObjList.add(explodeObj);
                GameUntils.removeList.add(explodeObj);


                bossBullet.x=-100;
                bossBullet.y=-100;

                GameUntils.removeList.add(bossBullet);

                health--;
                if(health==0){
                    GameWin.state=3;
                }
            }
        }

      //我方飞机与小Boss子弹碰撞
        for (LittleBoss1Bullet littleBoss1Bullet : GameUntils.littleboss1BulletList) {
            //遍历所有小Boss子弹
            if (this.getRec().intersects(littleBoss1Bullet.getRec())){
                //碰撞后出现爆炸动画
                ExplodeObj explodeObj=new ExplodeObj(x,y);
                GameUntils.explodeObjList.add(explodeObj);
                GameUntils.removeList.add(explodeObj);


                littleBoss1Bullet.x=-100;
                littleBoss1Bullet.y=-100;

                GameUntils.removeList.add(littleBoss1Bullet);

                health--;
                if(health==0){
                    GameWin.state=3;
                }
            }
        }

        //我方飞机与大飞机子弹碰撞
        for (Enemy2BulletObj enemy2BulletObj : GameUntils.enemy2BulletObjList ){
            //遍历所有大飞机子弹
            if (this.getRec().intersects(enemy2BulletObj.getRec())){
                //碰撞后出现爆炸动画
                ExplodeObj explodeObj=new ExplodeObj(x,y);
                GameUntils.explodeObjList.add(explodeObj);
                GameUntils.removeList.add(explodeObj);


                enemy2BulletObj.x=-100;
                enemy2BulletObj.y=-100;

                GameUntils.removeList.add(enemy2BulletObj);
                health--;
                if(health==0){
                    GameWin.state=3;
                }
            }
        }

        //我方飞机与补给包碰撞后，补给包消失，我方飞机不消失
        for (GiftObj giftObj : GameUntils.giftObjList) {
            if (this.getRec().intersects(giftObj.getRec())){
                giftObj.x=-100;
                giftObj.y=-100;
                GameUntils.removeList.add(giftObj);
                giftCount++;  //子弹速度等级提升
            }
        }

        //我方飞机与小boss补给包碰撞后，补给包消失，我方飞机不消失
        for (BossGiftObj bossgiftObj : GameUntils.bossgiftObjList) {
            if (this.getRec().intersects(bossgiftObj.getRec())){
                bossgiftObj.x=-100;
                bossgiftObj.y=-100;
                GameUntils.removeList.add(bossgiftObj);

                bossGiftCount++;
            }
        }
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
