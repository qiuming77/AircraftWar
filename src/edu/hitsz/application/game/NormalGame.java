package edu.hitsz.application.game;

import edu.hitsz.application.ImageManager;

public class NormalGame extends Game{


    public NormalGame(boolean musicUsed, int gameMode) {
        super(musicUsed, gameMode);
        ImageManager.setBackgroundImage2();
        changeModeRate();
    }

    @Override
    protected void changeModeRate() {
        eliteRate = 0.3;
        enemyMaxNumber = 5;
        bloodRate = 2;
        bulletPowerRate = 1.5;
        System.out.println("普通模式");
    }
}
