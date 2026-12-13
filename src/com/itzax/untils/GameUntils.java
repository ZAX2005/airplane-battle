package com.itzax.untils;

import com.itzax.obj.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

//游戏工具类
public class GameUntils {

    public static Image yuanshenImg =Toolkit.getDefaultToolkit().getImage("imgs/yuanshen.png");
    public static Image bgImg =Toolkit.getDefaultToolkit().getImage("imgs/bg.jpg");//获取背景图
    public static Image bossImg =Toolkit.getDefaultToolkit().getImage("imgs/boss.png");//获取敌方Boss图片
    public static Image planeImg =Toolkit.getDefaultToolkit().getImage("imgs/plane.png");//获取我方飞机图片
    public static Image explodeImg =Toolkit.getDefaultToolkit().getImage("imgs/explode/e6.gif");//获取爆炸效果图片
    public static Image shellImg =Toolkit.getDefaultToolkit().getImage("imgs/shell.png");//获取子弹图片
    public static Image enemy1Img =Toolkit.getDefaultToolkit().getImage("imgs/enemy1.png");//获取敌方小飞机
    public static Image bossBulletImg =Toolkit.getDefaultToolkit().getImage("imgs/bossbullet.png");//获取Boss子弹
    public static Image enemy2Img=Toolkit.getDefaultToolkit().getImage("imgs/enemy2.png");//获取大飞机
    public static Image enemy2BulletImg=Toolkit.getDefaultToolkit().getImage("imgs/enemy2bullet.png");//获取大飞机子弹
    public static Image giftImg=Toolkit.getDefaultToolkit().getImage("imgs/gift.png");//获取补给包图片
    public static Image shell2Img=Toolkit.getDefaultToolkit().getImage("imgs/shell2.png");//获取我方第二种子弹图片
    public static Image littleboss1Img =Toolkit.getDefaultToolkit().getImage("imgs/littleboss1.png");//获取敌方小Boss图片
    public static Image littleboss1BulletImg =Toolkit.getDefaultToolkit().getImage("imgs/littleboss1bullet.png");//获取敌方小Boss子弹图片
    public static Image bossgiftImg=Toolkit.getDefaultToolkit().getImage("imgs/bossgift.png");//获取小Boss补给包图片
    public static Image shell3Img=Toolkit.getDefaultToolkit().getImage("imgs/shell3.2.png");//获取我方第三种子弹图片
    public static Image warningImg=Toolkit.getDefaultToolkit().getImage("imgs/warning.gif");//获取预警图片

    public static List<ShellObj>shellObjList=new ArrayList<>(); //创建我方飞机子弹的集合
    public static List<GameObj>gameObjList=new ArrayList<>();//所有元素的集合
    public static List<Enemy1Obj>enemy1ObjList=new ArrayList<>();//创建敌方小飞机集合
    public static List<GameObj>removeList=new ArrayList<>();//移除游戏窗口元素集合
    public static List<BossBullet>bossBulletList=new ArrayList<>();//Boss子弹的集合
    public static List<ExplodeObj>explodeObjList=new ArrayList<>();//爆炸集合
    public static List<Enemy2Odj>enemy2OdjList=new ArrayList<>();//大飞机的集合
    public static List<Enemy2BulletObj>enemy2BulletObjList=new ArrayList<>();//大飞机子弹的集合
    public static List<GiftObj>giftObjList=new ArrayList<>();//补给包的集合
    public static List<LittleBoss1Bullet>littleboss1BulletList=new ArrayList<>();//小Boss子弹的集合
    public static List<BossGiftObj>bossgiftObjList=new ArrayList<>();//小Boss补给包的集合

    //绘制文字方法
    public static void drawWorld(Graphics gImage,String str,Color color,int size,int x,int y){
        gImage.setColor(color);
        gImage.setFont(new Font("仿宋",Font.BOLD,size));
        gImage.drawString(str,x,y);
    }

}
