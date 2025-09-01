package edu.hitsz.props;

import edu.hitsz.aircraft.AbstractAircraft;

public class PropBlood extends AbstractProps {


    public PropBlood(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void effect(AbstractAircraft hero) {
        if(hero.getHp() >800){
            hero.setHp(1000);
        }else{
            hero.setHp(hero.getHp()+200);
        }
    }
}
