package com.itzax;

import com.itzax.obj.*;
import com.itzax.untils.GameUntils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameWin extends JFrame {
    //记录游戏状态的变量
    //0-未开始；1-游戏中；2-暂停；3-失败；4-通关
    public static int state=0;

    BgObj bgObj = new BgObj(GameUntils.bgImg,0,-1800,2);//背景图的移动
    PlaneObj planeObj=new PlaneObj(GameUntils.planeImg,37,41,290,550,0,this);//我方飞机对象
    //  ShellObj shellObj=new ShellObj(GameUntils.shellImg,14,29,planeObj.getX(), planeObj.getY(), 5,this);//我方子弹对象
    BossObj bossObj = new BossObj(GameUntils.bossImg,240,174,180,-180,3,this);//Boos对象
    LittleBoss1 littleBoss1=new LittleBoss1(GameUntils.littleboss1Img,172,112,300,-150,2,this);//小Boss
    WaringObj waringObj =new WaringObj(GameUntils.warningImg,599,90,0,350,0,this);//预警

    //定义一个图片缓存变量
    Image offScreenImage = null;

    // 记录游戏绘制次数
   public static int count = 1;

    //定义一个变量记录游戏得分
    public static int score=0;

    //定义一个变量来记录我方飞机的索引(用于跟踪导弹)
    public  static  int planeindex=0;

    public void launch(){
        //窗口是否可见
        this.setVisible(true);
        //窗口大小
        this.setSize(600, 800);
        //窗口位置
        this.setLocationRelativeTo(null);
        //窗口标题
        this.setTitle("雷霆战机1.0");
        //关闭窗口会自动结束进程
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //所有要绘制的游戏物体全部放入游戏对象集合中
        GameUntils.gameObjList.add(bgObj);
        GameUntils.gameObjList.add(planeObj);

        //拿到我方飞机的索引值
        planeindex=GameUntils.gameObjList.indexOf(planeObj);

        //监听事件
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
            if (e.getButton() == 1&&state==0) {
                state=1;
                repaint();
            }
            }
        });
        //添加键盘监听事件
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                //空格键
                if (e.getKeyCode() == 32) {
                    if(state==1){
                        state=2;
                    } else if (state==2) {
                        state=1;

                    }
                }
            }
        });

        while (true){
            createObj();
            repaint();
            try {
                Thread.sleep(25);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


    //绘画游戏面板
    @Override
    public void paint(Graphics g) {

        if (offScreenImage == null) {
            offScreenImage = createImage(getWidth(), getHeight());
        }
        Graphics gImage = offScreenImage.getGraphics();
        gImage.fillRect(0, 0, getWidth(), getHeight());

        //游戏未开始
        if(state==0 ){

            //加入图片
//            gImage.drawImage(GameUntils.bgImg,0,0,null);
//            gImage.drawImage(GameUntils.bossImg,190,70,null);
//            gImage.drawImage(GameUntils.planeImg,280,570,null);
//            gImage.drawImage(GameUntils.explodeImg,270,350,null);
            gImage.drawImage(GameUntils.yuanshenImg,0,0,null);

            //加入文字信息
//            gImage.setColor(Color.white);
//            gImage.setFont(new Font("仿宋",Font.BOLD,90));
//            gImage.drawString("原神",180,350);

        }

        //游戏开始
        if(state==1){

            //添加爆炸效果
            GameUntils.gameObjList.addAll(GameUntils.explodeObjList);

            for (int i = 0; i < GameUntils.gameObjList.size(); i++) {
                //绘制计分板
                GameUntils.drawWorld(gImage,score+"分",Color.GREEN,40,30,100);
                //绘制血量
                GameUntils.drawWorld(gImage,PlaneObj.health+"血量",Color.GREEN,30,30,750);
                GameUntils.gameObjList.get(i).paintSelf(gImage);
            }
            GameUntils.gameObjList.removeAll(GameUntils.removeList);//相撞移除元素

            count++;
        }

        //游戏暂停
        if (state==2) {
            gImage.drawImage(GameUntils.bgImg,0,0,null);
            GameUntils.drawWorld(gImage,"游戏已暂停",Color.YELLOW,30,220,300);
        }

        //游戏失败
        if (state==3) {
            gImage.drawImage(GameUntils.bgImg,0,0,null);
            GameUntils.drawWorld(gImage,"游戏失败",Color.RED,30,220,300);
        }

        //游戏通关
        if (state==4) {
            gImage.drawImage(GameUntils.bgImg,0,0,null);
            GameUntils.drawWorld(gImage,"游戏通关",Color.GREEN,30,220,300);
            GameUntils.drawWorld(gImage,score+"分",Color.GREEN,40,240,500);
        }




        g.drawImage(offScreenImage,0,0,null);


    }

    //创造生成
    void createObj() {

        //生成我方子弹*****
        if (count %(15-PlaneObj.giftCount)== 0) {
            if (PlaneObj.giftCount>3&&planeObj.bossGiftCount==0){    //吃到三个buff，升级四层弹道
                ShellObj shellObj1 = new ShellObj(GameUntils.shell2Img,44,67,planeObj.getX()+24, planeObj.getY()-20,5,this );
                ShellObj shellObj2 = new ShellObj(GameUntils.shell2Img,44,67,planeObj.getX()-12, planeObj.getY()-20,5,this );
                //添加新子弹到子弹集合中
                GameUntils.shellObjList.add(shellObj1);
                GameUntils.shellObjList.add(shellObj2);
                //添加新子弹到游戏对象集合中
                GameUntils.gameObjList.add(shellObj1);
                GameUntils.gameObjList.add(shellObj2);
            }

            else if (PlaneObj.giftCount>1&&planeObj.bossGiftCount==0){  //吃到一个Buff，升级双层弹道
                ShellObj shellObj1 = new ShellObj(GameUntils.shell2Img,44,67,planeObj.getX()+3, planeObj.getY()-20,5,this );
                GameUntils.shellObjList.add(shellObj1);
                GameUntils.gameObjList.add(shellObj1);
            }
            else if (planeObj.bossGiftCount>=1) {   //吃到小Boss buff,升级最终弹道
                ShellObj shellObj1 = new ShellObj(GameUntils.shell3Img,44,67,planeObj.getX()+5, planeObj.getY()-20,5,this );
                ShellObj shellObj2 = new ShellObj(GameUntils.shell3Img,44,67,planeObj.getX()-15, planeObj.getY()-20,5,this );
                ShellObj shellObj3 = new ShellObj(GameUntils.shell3Img,44,67,planeObj.getX()+25, planeObj.getY()-20,5,this );
                //添加新子弹到子弹集合中
                GameUntils.shellObjList.add(shellObj1);
                GameUntils.shellObjList.add(shellObj2);
                GameUntils.shellObjList.add(shellObj3);
                //添加新子弹到游戏对象集合中
                GameUntils.gameObjList.add(shellObj1);
                GameUntils.gameObjList.add(shellObj2);
                GameUntils.gameObjList.add(shellObj3);
            } else {
                //实例化一颗子弹
                ShellObj shellObj = new ShellObj(GameUntils.shellImg, 14, 29, planeObj.getX() + 12, planeObj.getY() - 20, 10, this);
                //添加新子弹到子弹集合中
                GameUntils.shellObjList.add(shellObj);
                //添加新子弹到游戏对象集合中
                GameUntils.gameObjList.add(shellObj);
            }

    }

        //生成敌机*****
        if (count %30== 0) {
            int x=(int)(Math.random()*10*60);
        //实例化一个敌方飞机
            Enemy1Obj enemy1Obj=new Enemy1Obj(GameUntils.enemy1Img,32,24,x,0,5,this);

            GameUntils.enemy1ObjList.add(enemy1Obj);
            GameUntils.gameObjList.add(enemy1Obj);

    }

        //生成预警
        if (count == 1050) {
            GameUntils.gameObjList.add(waringObj);
        }
        if (count == 1100) {
            GameUntils.removeList.add(waringObj);
        }


        //生成Boss*****
        if (count  ==1200) {
            //Boss的出现
            GameUntils.gameObjList.add(bossObj);
        }
        if (count  % 30==0) {
            //Boss子弹的发射
            if ( GameUntils.gameObjList.contains(bossObj)){
                                                                               //Boss子弹的参数
                BossBullet bossBullet=new BossBullet(GameUntils.bossBulletImg,86,85,bossObj.getX()+90,bossObj.getY()+100,9,this);
                GameUntils.bossBulletList.add(bossBullet);
                GameUntils.gameObjList.add(bossBullet);
            }
        }


        //生成第二种敌机*****
        if(count%25==0){

        if (count %100== 0) {
            int x=(int)(Math.random()*10*50);
            //实例化一个敌方飞机2号
            Enemy2Odj enemy2Odj = new Enemy2Odj(GameUntils.enemy2Img,44,67,x,0,5,this);

            GameUntils.enemy2OdjList.add(enemy2Odj);
            GameUntils.gameObjList.add(enemy2Odj);

        }
        if (GameUntils.enemy2OdjList.size()>0) {
            //获得敌方飞机2号的x轴和y轴
            Enemy2Odj enemy2Odj=GameUntils.enemy2OdjList.get(GameUntils.enemy2OdjList.size()-1);
            int x=enemy2Odj.getX();
            int y=enemy2Odj.getY();
            //发射子弹
            Enemy2BulletObj enemy2BulletObj = new Enemy2BulletObj(GameUntils.enemy2BulletImg,14,25,x+17,y+55,6,this);
            GameUntils.enemy2BulletObjList.add(enemy2BulletObj);
            GameUntils.gameObjList.add(enemy2BulletObj);
        }
        }

        //生成小Boss*****
        if (count  ==200) {
            //小Boss的出现
            GameUntils.gameObjList.add(littleBoss1);
        }
            if (count % 40 == 0) {
                if (GameUntils.gameObjList.contains(littleBoss1)) {
                    //Boss子弹的参数
                    LittleBoss1Bullet littleBoss1Bullet = new LittleBoss1Bullet(GameUntils.littleboss1BulletImg, 21, 59, littleBoss1.getX()+78, littleBoss1.getY()+100, 8, this);
                    GameUntils.littleboss1BulletList.add(littleBoss1Bullet);
                    GameUntils.gameObjList.add(littleBoss1Bullet);

            }
        }
    }
    public static void main(String[] args) {
        GameWin gameWin = new GameWin();
        gameWin.launch();
    }


}
