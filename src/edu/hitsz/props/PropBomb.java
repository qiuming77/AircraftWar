package edu.hitsz.props;

import edu.hitsz.aircraft.AbstractAircraft;

import java.util.ArrayList;
import java.util.List;

public class PropBomb extends AbstractProps{
    public PropBomb(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    private List<Subscriber> effectedSubscribers = new ArrayList<>();

    public void addEffectedSubscribers(Subscriber subscrier){effectedSubscribers.add(subscrier);}
    public void removeEffectedSubscribers(Subscriber subscriber){
        effectedSubscribers.remove(subscriber);
    }

    public void notifyEneniesBomb(){
        for(Subscriber s:effectedSubscribers){
            s.isBombed();
        }
    }

    @Override
    public void effect(AbstractAircraft e) {
        notifyEneniesBomb();
        System.out.println("BombSupply active!");

    }
}
