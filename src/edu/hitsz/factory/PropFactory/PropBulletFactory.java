package edu.hitsz.factory.PropFactory;

import edu.hitsz.factory.PropFactory.PropFactory;
import edu.hitsz.props.AbstractProps;
import edu.hitsz.props.PropBullet;

public class PropBulletFactory implements PropFactory {
    @Override
    public AbstractProps createProp(int locationX, int locationY, int speedX, int speedY) {
        return new PropBullet(locationX,locationY,speedX,speedY);
    }
}
