package edu.hitsz.aircraft;

import edu.hitsz.aircraft.shootStrategy.Direct;
import edu.hitsz.aircraft.shootStrategy.Ring;
import edu.hitsz.aircraft.shootStrategy.Scatter;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.props.AbstractProps;

import java.util.LinkedList;
import java.util.List;

import static javax.security.auth.callback.ConfirmationCallback.NO;

public class BossEnemy extends AbstractEnemyAircraft {

    /**
     * @param locationX 英雄机位置x坐标
     * @param locationY 英雄机位置y坐标
     * @param speedX 英雄机射出的子弹的基准速度（英雄机无特定速度）s
     * @param speedY 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param hp    初始生命值
     */

    private boolean movingRight = true;
    private int horizontalMoveSpeed = 2;

    public BossEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, 0,100);
        this.setShootStrategy(new Ring());
        this.direction = 1;
    }

    @Override
    public void forward() {


        super.forward();


        if (movingRight) {
            if (locationX < Main.WINDOW_WIDTH - 50) {
                locationX += horizontalMoveSpeed;
            } else {
                movingRight = false;
            }
        } else {
            if (locationX > 50) {
                locationX -= horizontalMoveSpeed;
            } else {
                movingRight = true;
            }
        }
        if (locationY >= Main.WINDOW_HEIGHT ) {
            vanish();
        }
    }

    @Override
    public void isBombed(){


    }

    @Override
    public boolean getWasBombed() {return wasBombed;}


}
