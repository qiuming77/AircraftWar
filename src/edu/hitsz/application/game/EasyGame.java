package edu.hitsz.application.game;

import edu.hitsz.application.ImageManager;

public class EasyGame extends Game{


    public EasyGame(boolean musicUsed, int gameMode) {
        super(musicUsed, gameMode);
        ImageManager.setBackgroundImage1();
        changeModeRate();
    }

    @Override
    protected void changeModeRate() {
       System.out.println("简单模式");
        eliteRate = 0.5;
        enemyMaxNumber = 4;
        bloodRate = 1;
        bulletPowerRate = 1;
        bossComingScore = 800;

    }
}
