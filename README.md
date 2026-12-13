# 雷霆战机（Java Swing）

```
![游戏界面](screenshot.png)
```

使用 Java Swing 实现的纵向卷轴射击游戏，包含多种敌机类型、Boss 战、补给掉落与爆炸特效系统。

## 技术栈

Java 8+ / Swing / AWT，无第三方依赖。

## 运行方式

1. 用 IntelliJ IDEA 打开项目根目录
2. File → Project Structure → SDK 选择 JDK 8 或以上
3. 确认 `src` 已标记为 Sources Root
4. 运行 `com.itzax.GameWin` 的 main 方法

**注意：必须在项目根目录下启动，程序通过相对路径 `imgs/` 加载图片资源，路径不对会导致黑屏。**

## 项目结构

```
src/com/itzax/GameWin.java    主窗口与游戏主循环
src/com/itzax/obj/            游戏对象（我方飞机、敌机、Boss、子弹、爆炸特效、补给）
src/com/itzax/untils/         工具类，负责图片资源加载
imgs/                         游戏图片与动画资源
```

## 操作说明

| 操作 | 功能 |
|---|---|
| 鼠标移动 | 控制我方飞机位置 |
| 鼠标左键点击 | 开始游戏 |
| 空格键 | 暂停 / 继续游戏 |

子弹为自动发射，无需按键，射速随拾取的补给升级而提升。

## 实现要点

- 基于 `GameObj` 基类派生各类游戏对象，统一处理移动与绘制
- 双缓冲绘制避免画面闪烁
- 游戏状态机管理未开始、进行中、暂停、失败、通关五种状态