package edu.hitsz.factory.PropFactory;

import edu.hitsz.factory.PropFactory.PropFactory;
import edu.hitsz.props.AbstractProps;
import edu.hitsz.props.PropBullet;
import edu.hitsz.props.PropBulletPlus;

public class PropBulletPlusFactory implements PropFactory {
    @Override
    public AbstractProps createProp(int locationX, int locationY, int speedX, int speedY) {
        return new PropBulletPlus(locationX,locationY,speedX,speedY);
    }
}
