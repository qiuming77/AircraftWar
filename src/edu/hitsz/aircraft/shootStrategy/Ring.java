package edu.hitsz.aircraft.shootStrategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.AbstractEnemyAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class Ring implements  ShootStrategy{
    public List<BaseBullet> shoot(AbstractAircraft abstractAircraft) {

        abstractAircraft.setShootNum(20);

        List<BaseBullet> res = new LinkedList<>();
        int x = abstractAircraft.getLocationX();
        int y = abstractAircraft.getLocationY();
        double radius = 50; // 环形半径
        // 每颗子弹的发射角度
        double angleStep = 360.0 / abstractAircraft.getShootNum();  // 散射360度
        BaseBullet bullet;
        for(int i=0; i<abstractAircraft.getShootNum(); i++){
            double angle = Math.toRadians(angleStep * i);  // 转换为弧度
            int speedX = (int) (Math.cos(angle) * (abstractAircraft.getSpeedY()+10));  // 计算水平速度分量
            int speedY = (int) (Math.sin(angle) * (abstractAircraft.getSpeedY()+10));  // 计算垂直速度分量
            int offsetX = (int) (Math.cos(angle) * radius); // 计算相对于飞机位置的横向偏移量
            int offsetY = (int) (Math.sin(angle) * radius); // 计算相对于飞机位置的纵向偏移量

            int bulletX = x + offsetX;
            int bulletY = y + offsetY;
            if(abstractAircraft instanceof AbstractEnemyAircraft){
                bullet = new EnemyBullet(bulletX, bulletY, speedX, speedY, abstractAircraft.getPower());
                res.add(bullet);
            }else {
                bullet = new HeroBullet(bulletX, bulletY, speedX, speedY, abstractAircraft.getPower());
                res.add(bullet);
            }
        }
        return res;
    }
}
