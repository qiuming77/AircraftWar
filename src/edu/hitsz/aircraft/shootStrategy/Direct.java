package edu.hitsz.aircraft.shootStrategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.AbstractEnemyAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;
public class Direct implements ShootStrategy {
    @Override
    public List<BaseBullet> shoot(AbstractAircraft abstractAircraft) {
        abstractAircraft.setShootNum(1);
        abstractAircraft.setPower(30);
        if(abstractAircraft instanceof AbstractEnemyAircraft){
            abstractAircraft.setDirection(1);
        }
        else{
            abstractAircraft.setDirection(-1);
        }
        List<BaseBullet> res = new LinkedList<>();
        int x = abstractAircraft.getLocationX();
        int y = abstractAircraft.getLocationY() + abstractAircraft.getDirection()*2;
        int speedX = 0;
        int speedY = abstractAircraft.getSpeedY()+ abstractAircraft.getDirection()*5;
        BaseBullet bullet;
        for(int i=0; i< abstractAircraft.getShootNum(); i++){
            // 子弹发射位置相对飞机位置向前偏移
            // 多个子弹横向分散
            if(abstractAircraft instanceof AbstractEnemyAircraft){
                bullet = new EnemyBullet(x + (i*2 - abstractAircraft.getShootNum() + 1)*10, y, speedX, speedY, abstractAircraft.getPower());
                res.add(bullet);
            }
            else{
                bullet = new HeroBullet(x + (i*2 - abstractAircraft.getShootNum() + 1)*10, y, speedX, speedY, abstractAircraft.getPower());
                res.add(bullet);
            }
        }
        return res;
    }
}

