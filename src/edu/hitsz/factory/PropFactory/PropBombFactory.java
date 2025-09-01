package edu.hitsz.factory.PropFactory;

import edu.hitsz.factory.PropFactory.PropFactory;
import edu.hitsz.props.AbstractProps;
import edu.hitsz.props.PropBomb;

public class PropBombFactory implements PropFactory {
    @Override
    public AbstractProps createProp(int locationX, int locationY, int speedX, int speedY) {
        return new PropBomb(locationX,locationY,speedX,speedY);
    }
}
