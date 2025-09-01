package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.props.AbstractProps;


import java.util.List;

/**
 * 敌机的抽象父类
 *
 * @author Shiping Liu
 */

public abstract class AbstractEnemyAircraft extends AbstractAircraft{
    /**
     * 生命值
     */
    protected int maxHp;
    protected int hp = 20;

    public AbstractEnemyAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.hp = hp;
        this.maxHp = hp;
    }

    /**
     * 生命值减少的方法
     * @param decrease
     */
    public void decreaseHp(int decrease){
        hp -= decrease;
        if(hp <= 0){
            hp = 0;
            vanish();
        }
    }

    public  int getHp()
    {return hp;}

    protected boolean wasBombed =false;

    public abstract boolean getWasBombed();
    public abstract void isBombed();


}
