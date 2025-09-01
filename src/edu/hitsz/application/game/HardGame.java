package edu.hitsz.application.game;

import edu.hitsz.application.ImageManager;

public class HardGame extends Game{


    public HardGame(boolean musicUsed, int gameMode) {
        super(musicUsed, gameMode);
        ImageManager.setBackgroundImage3();
        changeModeRate();
    }

    @Override
    protected void changeModeRate() {
        enemyMaxNumber = 7;
        eliteRate = 0.4;
        bloodRate = 2.0;
        bulletPowerRate = 2;
        bossComingScore = 200;
        System.out.println("困难模式");
    }


}
