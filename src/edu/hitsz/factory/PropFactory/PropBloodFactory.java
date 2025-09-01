package edu.hitsz.factory.PropFactory;

import edu.hitsz.props.AbstractProps;
import edu.hitsz.props.PropBlood;

public class PropBloodFactory implements PropFactory{
    @Override
    public AbstractProps createProp(int locationX, int locationY, int speedX, int speedY) {
        return new PropBlood(locationX,locationY,speedX,speedY);
    }
}
