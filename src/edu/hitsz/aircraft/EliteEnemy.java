package edu.hitsz.aircraft;

import edu.hitsz.aircraft.shootStrategy.Direct;
import edu.hitsz.aircraft.shootStrategy.Scatter;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.props.AbstractProps;

import java.util.LinkedList;
import java.util.List;

public class EliteEnemy extends AbstractEnemyAircraft{
    /**攻击方式 */

    /**
     * 子弹一次发射数量
     */
    private int shootNum = 1;

    /**
     * 子弹伤害
     */
    private int power = 30;

    /**
     * 子弹射击方向 (向上发射：1，向下发射：-1)
     */
    private int direction = 1;

    private boolean movingRight = true;   // 初始方向向右

    private int horizontalMoveSpeed = 2;//水平移动速度

    /**
     * @param locationX 英雄机位置x坐标
     * @param locationY 英雄机位置y坐标
     * @param speedX 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param speedY 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param hp    初始生命值
     */
    public EliteEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, 50);
        this.setShootStrategy(new Direct());
    }


    @Override
    public void forward() {


            super.forward();
            // 实现左右循环移动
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

        this.vanish();
        wasBombed = true;
    }

    @Override
    public boolean getWasBombed(){
        return wasBombed;
    }

    
}

