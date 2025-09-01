package edu.hitsz.application.game;

import edu.hitsz.Dao.Player;
import edu.hitsz.Dao.PlayerDaoImplFile;
import edu.hitsz.aircraft.*;
import edu.hitsz.aircraft.shootStrategy.Direct;
import edu.hitsz.aircraft.shootStrategy.Scatter;
import edu.hitsz.application.HeroController;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.factory.EnemyFactory.*;
import edu.hitsz.factory.PropFactory.PropBloodFactory;
import edu.hitsz.factory.PropFactory.PropBombFactory;
import edu.hitsz.factory.PropFactory.PropBulletFactory;
import edu.hitsz.factory.PropFactory.PropBulletPlusFactory;
import edu.hitsz.props.*;
import edu.hitsz.swingGUI.ScoreTable;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;
import edu.hitsz.musicThread.musicControl;
import edu.hitsz.musicThread.BGMThread;
import edu.hitsz.musicThread.MusicThread;


import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.EOFException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;

/**
 * 游戏主面板，游戏启动
 *
 * @author hitsz
 */
 abstract  public class Game extends JPanel {

    private int backGroundTop = 0;

    /**
     * Scheduled 线程池，用于任务调度
     */
    private final ScheduledExecutorService executorService;

    /**
     * 时间间隔(ms)，控制刷新频率
     */
    private int timeInterval = 40;

    private final HeroAircraft heroAircraft;
    private Cloud cloud;
    private final List<AbstractEnemyAircraft> enemyAircrafts;
    private final List<BaseBullet> heroBullets;
    private final List<BaseBullet> enemyBullets;

    private final List<AbstractProps> props;
    protected MobEnemyFactory mobEnemyFactory=new MobEnemyFactory();
    protected EliteEnemyFactory eliteEnemyFactory = new EliteEnemyFactory();
    protected SuperEliteEnemyFactory superEliteEnemyFactory = new SuperEliteEnemyFactory();
    protected BossEnemyFactory bossEnemyFactory = new BossEnemyFactory();
    protected PropBombFactory propBombFactory = new PropBombFactory();
    protected PropBloodFactory propBloodFactory = new PropBloodFactory();
    protected PropBulletFactory propBulletFactory = new PropBulletFactory();
    protected PropBulletPlusFactory propBulletPlusFactory = new PropBulletPlusFactory();






    /**
     * 屏幕中出现的敌机最大数量
     */
    protected int enemyMaxNumber = 5;

    /**
     * 当前得分
     */
    private int score = 0;
    /**
     * 当前时刻
     */
    private int time = 0;




    /**
     * 敌机血量倍率
     */
    protected double bloodRate = 1;

    /**
     * 子弹伤害倍率
     */
    protected double bulletPowerRate=1;

    /**
     * BOSS敌机产生分数阈值
     */

    protected int bossComingScore = 500;


    protected double eliteRate = 0.5;

    private int bossTime = 0;//击落boss的数量

    private int bossHp = 200;



    /**
     * 周期（ms)
     * 指示子弹的发射、敌机的产生频率
     */
    private int cycleDuration = 600;
    private int cycleTime = 0;
    private musicControl musicControl;
    /**
     * 游戏结束标志
     */
    private boolean gameOverFlag = false;

    private int gameMode;

    public Game( boolean musicUsed, int gameMode) {

        heroAircraft =  HeroAircraft.getInstance();
        cloud = Cloud.getInstance();
        enemyAircrafts = new LinkedList<>();
        heroBullets = new LinkedList<>();
        enemyBullets = new LinkedList<>();
        props = new LinkedList<>();

        /**
         * Scheduled 线程池，用于定时任务调度
         * 关于alibaba code guide：可命名的 ThreadFactory 一般需要第三方包
         * apache 第三方库： org.apache.commons.lang3.concurrent.BasicThreadFactory
         */
        this.executorService = new ScheduledThreadPoolExecutor(1,
                new BasicThreadFactory.Builder().namingPattern("game-action-%d").daemon(true).build());

        //启动英雄机鼠标监听
        new HeroController(this, heroAircraft);

        musicControl = new musicControl(musicUsed);

        this.gameMode = gameMode;

    }

    /**
     * 游戏启动入口，执行游戏逻辑
     */
    public void action() {

        musicControl.bgmPlay();
        System.out.println("bgm");

        // 定时任务：绘制、对象产生、碰撞判定、击毁及结束判定
        Runnable task = () -> {

            time += timeInterval;

            AbstractEnemyAircraft enemyAircraft;

            // 周期性执行（控制频率）
            if (timeCountAndNewCycleJudge()) {
                System.out.println(time);

                // 新敌机产生
                Random numList1 = new Random();
                double num1 = numList1.nextDouble();

                if (enemyAircrafts.size() < enemyMaxNumber) {
                    if(num1 <eliteRate){
                        enemyAircraft =  mobEnemyFactory.createEnemy(
                                (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
                                (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
                                0,
                                10,
                                30
                        );

                        enemyAircraft.setHp((int)(enemyAircraft.getHp()*bloodRate));
                        enemyAircraft.setPower((int)(enemyAircraft.getPower()*bulletPowerRate));
                        enemyAircrafts.add(enemyAircraft);

                    }else if(num1>eliteRate &&num1<0.7){
                        enemyAircraft= superEliteEnemyFactory.createEnemy(
                                (int) (Math.random()*(Main.WINDOW_WIDTH - ImageManager.ELITE_IMAGE.getWidth())),
                                (int) (Math.random()*Main.WINDOW_HEIGHT*0.05),
                                0,
                                10,
                                30

                        );
                        enemyAircraft.setHp((int)(enemyAircraft.getHp()*bloodRate));
                        enemyAircraft.setPower((int)(enemyAircraft.getPower()*bulletPowerRate));
                        enemyAircrafts.add(enemyAircraft);// 将新创建的敌机添加到列表中
                    }else{
                        enemyAircraft = eliteEnemyFactory.createEnemy(
                                (int) (Math.random()*(Main.WINDOW_WIDTH - ImageManager.ELITE_IMAGE.getWidth())),
                                (int) (Math.random()*Main.WINDOW_HEIGHT*0.05),
                                0,
                                10,
                                30

                        );
                        enemyAircraft.setHp((int)(enemyAircraft.getHp()*bloodRate));
                        enemyAircraft.setPower((int)(enemyAircraft.getPower()*bulletPowerRate));
                        enemyAircrafts.add(enemyAircraft);// 将新创建的敌机添加到列表中
                    };


                }

                if(score>bossComingScore)
                {
                    Random numList2 = new Random();
                    int num2 = numList2.nextInt(8);
                    if(num2==1){
                        enemyAircraft = bossEnemyFactory.createEnemy(
                                (int) (Math.random()*(Main.WINDOW_WIDTH - ImageManager.ELITE_IMAGE.getWidth())),
                                (int) (Math.random()*Main.WINDOW_HEIGHT*0.05),
                                0,
                                0,
                                60

                        );
                        musicControl.bossComing();
                        System.out.println("BOSS bgm");
                        bossHp =(int)(enemyAircraft.getHp()*bloodRate) ;
                        if(gameMode==2){enemyAircraft.setHp(bossHp);}
                        enemyAircraft.setPower((int)(enemyAircraft.getPower()*bulletPowerRate));
                        enemyAircrafts.add(enemyAircraft);// 将新创建的敌机添加到列表中

                    }else if(num2==2&&gameMode==2){
                        cloud = Cloud.getInstance();
                    }

                }
                // 飞机射出子弹
                shootAction();

            }

            // 子弹移动
            bulletsMoveAction();
            // 飞机移动
            aircraftsMoveAction();
            cloudMoveAction();

            //加血道具移动

            propsMoveAction();
            // 撞击检测
            crashCheckAction();
            //计算分数
            scoresCaculante();

            // 后处理
            postProcessAction();

            //每个时刻重绘界面
            repaint();

            // 游戏结束检查英雄机是否存活
            if (heroAircraft.getHp() <= 0) {
                // 游戏结束
                executorService.shutdown();
                gameOverFlag = true;
                try {
                    gameOver();
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }

        };

        /**
         * 以固定延迟时间进行执行
         * 本次任务执行完成后，需要延迟设定的延迟时间，才会执行新的任务
         */
        executorService.scheduleWithFixedDelay(task, timeInterval, timeInterval, TimeUnit.MILLISECONDS);

    }

    private void propsMoveAction() {
        for(AbstractProps prop:props){
            prop.forward();
        }
    }

    private void gameOver() throws ClassNotFoundException, IOException {
        musicControl.gameOver();

        String name = JOptionPane.showInputDialog(null,"游戏结束！\n请输入玩家名");
        System.out.println("Game Over!");

        if(name!= null){
        Date date = new Date();
        SimpleDateFormat dataFormat = new SimpleDateFormat("MM-dd HH:mm");
        Player player = new Player(name,0,score,dataFormat.format(date));

        System.out.println("**********************************");
        System.out.println("             得分排行榜");
        System.out.println("**********************************");

            try {
                PlayerDaoImplFile PDIF = new PlayerDaoImplFile(gameMode);
                PDIF.addPlayer(player);
                PDIF.updatePlayer();
                PDIF.writeData();
                PDIF.readData();

            }catch (EOFException e){
            }catch (IOException | ClassNotFoundException e){
                e.printStackTrace();
            }

            Main.cardPanel.add(new ScoreTable(gameMode).getMainPanel());
            Main.cardLayout.last(Main.cardPanel);

        } else {
            Main.cardPanel.add(new ScoreTable(gameMode).getMainPanel());
            Main.cardLayout.last(Main.cardPanel);
        }
    }
    /*
    * 难度值变更
    * */
    protected abstract void changeModeRate();

    private void rateFresh(){
        if(gameMode == 2||gameMode == 1){
            eliteRate = eliteRate - bossTime*0.05;
            if(eliteRate<=0.1)eliteRate = 0.1;
            bloodRate = bloodRate + bossTime*0.05;
            bulletPowerRate = bulletPowerRate + (double) bossTime*0.01;
        }

        System.out.println("现在的难度为：精英机出现概率："+(1-eliteRate)
                +"，敌机血量倍率："+bloodRate
                +"，敌机子弹威力："+bulletPowerRate*10
                +",敌机最大数量为："+enemyMaxNumber
                +",敌机生成分数阈值为："+bossComingScore
                +",Boss敌机血量为: "+bossHp);

    }



    //***********************
    //      Action 各部分
    //***********************

    private boolean timeCountAndNewCycleJudge() {
        cycleTime += timeInterval;
        if (cycleTime >= cycleDuration && cycleTime - timeInterval < cycleTime) {
            // 跨越到新的周期
            cycleTime %= cycleDuration;
            return true;
        } else {
            return false;
        }
    }

    private void shootAction() {
        // TODO 敌机射击

        for (AbstractAircraft enemyAircraft : enemyAircrafts) {
            enemyBullets.addAll(enemyAircraft.doShoot(enemyAircraft));
        }
        // 英雄射击
        heroBullets.addAll(heroAircraft.doShoot(heroAircraft));
        musicControl.bullet();
    }

    private void bulletsMoveAction() {
        for (BaseBullet bullet : heroBullets) {
            bullet.forward();
        }
        for (BaseBullet bullet : enemyBullets) {
            bullet.forward();
        }
    }

    private void aircraftsMoveAction() {
        for (AbstractAircraft enemyAircraft : enemyAircrafts) {
            enemyAircraft.forward();
        }
    }
    private void cloudMoveAction(){
        cloud.forward();
    }


    /**
     * 碰撞检测：
     * 1. 敌机攻击英雄
     * 2. 英雄攻击/撞击敌机
     * 3. 英雄获得补给
     */
    private void crashCheckAction() {
        // TODO 敌机子弹攻击英雄
     for(BaseBullet bullet : enemyBullets){
            if(bullet.notValid()){
                continue;
            }

            if (heroAircraft.notValid()) {
                // 已被其他子弹击毁的英雄机，不再检测
                // 避免英雄机被多个子弹重复击毁的判定
                continue;
            }
            if(heroAircraft.crash(bullet)){
                //英雄机被子弹击中，生命值-5
                heroAircraft.decreaseHp(bullet.getPower());
                bullet.vanish();
                musicControl.hit();
            }


        }
                // 英雄子弹攻击敌机
        for (BaseBullet bullet : heroBullets) {
            if (bullet.notValid()) {
                continue;
            }
            for (AbstractAircraft enemyAircraft : enemyAircrafts) {
                if (enemyAircraft.notValid()) {
                    // 已被其他子弹击毁的敌机，不再检测
                    // 避免多个子弹重复击毁同一敌机的判定
                    continue;
                }
                if (enemyAircraft.crash(bullet)) {
                    // 敌机撞击到英雄机子弹
                    // 敌机损失一定生命值
                    enemyAircraft.decreaseHp(bullet.getPower());
                    bullet.vanish();
                    musicControl.hit();
                    if (enemyAircraft.notValid()) {
                        // TODO 获得分数，产生道具补给
                        // 敌机被击毁，增加得分
                        if (enemyAircraft instanceof EliteEnemy || enemyAircraft instanceof SuperEliteEnemy ) {
                            Random numList2 = new Random();
                            int num2 = numList2.nextInt(5);  // 生成一个0到4的随机数，其中4的情况代表不掉落任何道具

                            AbstractProps prop = null;
                            switch (num2) {
                                case 1:
                                    prop = propBloodFactory.createProp(
                                            enemyAircraft.getLocationX(),
                                            enemyAircraft.getLocationY(),
                                            0,
                                            5
                                    );
                                    break;
                                case 2:
                                    prop = propBombFactory.createProp(
                                            enemyAircraft.getLocationX(),
                                            enemyAircraft.getLocationY(),
                                            0,
                                            5
                                    );
                                    break;
                                case 3:
                                    prop = propBulletFactory.createProp(
                                            enemyAircraft.getLocationX(),
                                            enemyAircraft.getLocationY(),
                                            0,
                                            5
                                    );
                                    break;
                                case 4:
                                    prop = propBulletPlusFactory.createProp(
                                            enemyAircraft.getLocationX(),
                                            enemyAircraft.getLocationY(),
                                            0,
                                            5

                                    );
                                    break;
                                case 0:
                                    break;
                            }

                            // 如果产生了道具，则添加到集合中
                            if (prop != null) {
                                props.add(prop);
                            }
                        }else if(enemyAircraft instanceof BossEnemy ){
                            bossTime ++;

                            rateFresh();
                            musicControl.bgmPlay();
                            System.out.println("bgm");
                            Random numList = new Random();

                            // 随机生成掉落的道具数量，最多3个
                            int propCount = numList.nextInt(5);  // 生成0到3的随机数

                            for (int i = 0; i < propCount; i++) {
                                int num = numList.nextInt(5);  // 生成一个0到3的随机数，其中0代表不掉落任何道具
                                AbstractProps prop = null;
                                switch (num) {
                                    case 1:
                                        prop = propBloodFactory.createProp(
                                                enemyAircraft.getLocationX()-10,
                                                enemyAircraft.getLocationY(),
                                                0,
                                                5
                                        );
                                        break;
                                    case 2:
                                        prop = propBombFactory.createProp(
                                                enemyAircraft.getLocationX(),
                                                enemyAircraft.getLocationY(),
                                                0,
                                                5
                                        );
                                        break;
                                    case 3:
                                        prop = propBulletFactory.createProp(
                                                enemyAircraft.getLocationX()+10,
                                                enemyAircraft.getLocationY(),
                                                0,
                                                5
                                        );
                                        break;
                                    case 4:
                                        prop = propBulletPlusFactory.createProp(
                                                enemyAircraft.getLocationX(),
                                                enemyAircraft.getLocationY(),
                                                0,
                                                5

                                        );
                                        break;
                                    case 0:
                                        continue;  // 如果随机数是0，跳过这次循环，不生成道具
                                }

                                // 如果产生了道具，则添加到集合中
                                if (prop != null) {
                                    props.add(prop);
                                }
                            }
                        }
                    }

                }
                // 英雄机 与 敌机 相撞，均损毁
                if (enemyAircraft.crash(heroAircraft) || heroAircraft.crash(enemyAircraft)) {
                    enemyAircraft.vanish();
                    heroAircraft.decreaseHp(Integer.MAX_VALUE);
                }
            }
        }
//        for(AbstractEnemyAircraft enenmyAircraft:enemyAircrafts){
//
//        }
        // Todo: 我方获得道具，道具生效
        Iterator<AbstractProps> propIt = props.iterator();
        while (propIt.hasNext()) {
            AbstractProps prop = propIt.next();
            if (heroAircraft.crash(prop)) { // 检查英雄机是否与道具碰撞
                musicControl.propEffect(prop);
                if(prop instanceof PropBomb){
                    for (Subscriber s : enemyAircrafts) ((PropBomb) prop).addEffectedSubscribers(s);
                    for (Subscriber s : enemyBullets) ((PropBomb) prop).addEffectedSubscribers(s);
                    System.out.println("BombSupply active!");
                }
                prop.effect(heroAircraft);
                propIt.remove(); // 道具生效后移除
            }
        }

    }
    private void scoresCaculante(){
        for(AbstractEnemyAircraft e :enemyAircrafts){
            if(e.notValid()) {
                if(e instanceof MobEnemy)score += 10;
                else if(e instanceof EliteEnemy){

                    score += 20;
                }
                else if(e instanceof BossEnemy){
                    score += 200;

                }
            }
        }
    }

    /**
     * 后处理：
     * 1. 删除无效的子弹
     * 2. 删除无效的敌机
     * <p>
     * 无效的原因可能是撞击或者飞出边界
     */
    private void postProcessAction() {
        enemyBullets.removeIf(AbstractFlyingObject::notValid);
        heroBullets.removeIf(AbstractFlyingObject::notValid);
        enemyAircrafts.removeIf(AbstractFlyingObject::notValid);
        props.removeIf(AbstractProps::notValid);
    }


    //***********************
    //      Paint 各部分
    //***********************

    /**
     * 重写paint方法
     * 通过重复调用paint方法，实现游戏动画
     *
     * @param  g
     */
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // 绘制背景,图片滚动
        g.drawImage(ImageManager.BACKGROUND_IMAGE, 0, this.backGroundTop - Main.WINDOW_HEIGHT, null);
        g.drawImage(ImageManager.BACKGROUND_IMAGE, 0, this.backGroundTop, null);
        this.backGroundTop += 1;
        if (this.backGroundTop == Main.WINDOW_HEIGHT) {
            this.backGroundTop = 0;
        }

        // 先绘制子弹，后绘制飞机
        // 这样子弹显示在飞机的下层
        paintImageWithPositionRevised(g, enemyBullets);
        paintImageWithPositionRevised(g, heroBullets);
        paintImageWithPositionRevised(g,props);
        paintImageWithPositionRevised(g, enemyAircrafts);




        g.drawImage(ImageManager.HERO_IMAGE, heroAircraft.getLocationX() - ImageManager.HERO_IMAGE.getWidth() / 2,
                heroAircraft.getLocationY() - ImageManager.HERO_IMAGE.getHeight() / 2, null);
        if(gameMode==2){ g.drawImage(ImageManager.CLOUD_IMAGE, cloud.getLocationX() ,
                cloud.getLocationY() , null);}



        //绘制得分和生命值
        paintScoreAndLife(g);

    }

    private void paintImageWithPositionRevised(Graphics g, List<? extends AbstractFlyingObject> objects) {
        if (objects.size() == 0) {
            return;
        }

        for (AbstractFlyingObject object : objects) {
            BufferedImage image = object.getImage();
            assert image != null : objects.getClass().getName() + " has no image! ";
            g.drawImage(image, object.getLocationX() - image.getWidth() / 2,
                    object.getLocationY() - image.getHeight() / 2, null);
        }
    }

    private void paintScoreAndLife(Graphics g) {
        int x = 10;
        int y = 25;
        g.setColor(new Color(16711680));
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.drawString("SCORE:" + this.score, x, y);
        y = y + 20;
        g.drawString("LIFE:" + this.heroAircraft.getHp(), x, y);
    }


}
