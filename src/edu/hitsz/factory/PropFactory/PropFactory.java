package edu.hitsz.factory.PropFactory;

import edu.hitsz.props.AbstractProps;

public interface PropFactory {
    public AbstractProps createProp(int locationX,int locationY,int speedX,int speedY);
}
