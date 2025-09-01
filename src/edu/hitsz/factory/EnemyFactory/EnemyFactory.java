package edu.hitsz.factory.EnemyFactory;

import edu.hitsz.aircraft.AbstractEnemyAircraft;
import edu.hitsz.aircraft.EliteEnemy;

public interface EnemyFactory {

    public abstract AbstractEnemyAircraft createEnemy(int locationX, int locationY, int speedX, int speedY, int hp);
}
