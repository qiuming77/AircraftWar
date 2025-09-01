package edu.hitsz.props;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.shootStrategy.Direct;
import edu.hitsz.aircraft.shootStrategy.Ring;
import edu.hitsz.aircraft.shootStrategy.Scatter;

public class PropBullet extends AbstractProps{
    public PropBullet(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

        @Override
        public void effect(AbstractAircraft hero){

            Thread thread = new Thread(()->{
                if(hero.getShootStrategy() instanceof Direct){
                    hero.setShootStrategy(new Scatter());
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    hero.setShootStrategy(new Direct());
                }else {
                    try {
                        Thread.currentThread().sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            });
            thread.start();

            System.out.println("FireSupply active!");
        }
}
