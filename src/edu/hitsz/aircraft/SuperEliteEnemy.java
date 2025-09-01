package edu.hitsz.aircraft;

import edu.hitsz.aircraft.shootStrategy.Scatter;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.props.AbstractProps;

import java.util.LinkedList;
import java.util.List;
public class SuperEliteEnemy extends AbstractEnemyAircraft {


    private boolean movingRight = true;
    private int horizontalMoveSpeed = 2;

    /**
     * @param locationX 英雄机位置x坐标
     * @param locationY 英雄机位置y坐标
     * @param speedX 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param speedY 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param hp    初始生命值
     */
    public SuperEliteEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, 80);
        this.setShootStrategy(new Scatter());
        this.direction = 1;
        this.setHp(80);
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
        // 判定 y 轴向下飞行出界
        if (locationY >= Main.WINDOW_HEIGHT ) {
            vanish();
        }
    }
    @Override
    public void isBombed(){
        this.decreaseHp(10);
        wasBombed = true;
    }

    @Override
    public boolean getWasBombed(){
        return wasBombed;
    }
}
