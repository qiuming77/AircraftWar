package edu.hitsz.aircraft.shootStrategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.bullet.BaseBullet;

import java.util.LinkedList;
import java.util.List;

public class No implements ShootStrategy{
    public List<BaseBullet> shoot(AbstractAircraft abstractAircraft) {
        return new LinkedList<>();
    }
}
