package edu.hitsz.factory.EnemyFactory;

import edu.hitsz.aircraft.AbstractEnemyAircraft;
import edu.hitsz.aircraft.EliteEnemy;
import edu.hitsz.aircraft.SuperEliteEnemy;
public class SuperEliteEnemyFactory implements EnemyFactory{
    @Override
    public AbstractEnemyAircraft createEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        return new SuperEliteEnemy(locationX, locationY, speedX, speedY, hp);
    }
}
