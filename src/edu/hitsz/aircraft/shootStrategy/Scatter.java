package edu.hitsz.aircraft.shootStrategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.AbstractEnemyAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;
public class Scatter implements ShootStrategy {
    private  int shootNum;
    public List<BaseBullet> shoot(AbstractAircraft abstractAircraft) {



        abstractAircraft.setShootNum(3);

        List<BaseBullet> res = new LinkedList<>();
        int x = abstractAircraft.getLocationX();
        int y = abstractAircraft.getLocationY() + abstractAircraft.getDirection() *2;
        int speedY = abstractAircraft.getSpeedY() + abstractAircraft.getDirection() *5;
        for(int i = 0; i< abstractAircraft.getShootNum(); i++){
            // 子弹发射位置相对飞机位置向前偏移
            // 多个子弹横向分散
            int speedX = (i - 1) * 2; // 修改子弹的水平速度来实现扇形散射
            if(abstractAircraft instanceof AbstractEnemyAircraft) {
                BaseBullet bullet = new EnemyBullet(x + (i * 2 - abstractAircraft.getShootNum() + 1) * 10, y, speedX, speedY, abstractAircraft.getPower());
                res.add(bullet);
            }else{
                BaseBullet bullet = new HeroBullet(x + (i * 2 - abstractAircraft.getShootNum() + 1) * 10, y, speedX, speedY, abstractAircraft.getPower());
                res.add(bullet);
            }
        }
        return res;
    }
}


