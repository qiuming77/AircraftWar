package edu.hitsz.musicThread;


import edu.hitsz.props.AbstractProps;
import edu.hitsz.props.PropBomb;

public class musicControl {

    private boolean musicUsed;
    private BGMThread bgmThread = null;

    public musicControl (boolean useMusic){this.musicUsed = useMusic;}

    public void bgmPlay(){
        if(musicUsed){
            if(this.bgmThread != null) bgmThread.setStopped(true);
            bgmThread = new BGMThread("src/videos/bgm.wav");
            this.bgmThread.start();
        }

    }

    public void bossComing(){
        if(musicUsed){
            if(this.bgmThread!= null) bgmThread.setStopped(true);
            this.bgmThread = new BGMThread("src/videos/bgm_boss.wav");
            this.bgmThread.start();
        }
    }

    public void gameOver(){
        if(musicUsed){
            if(this.bgmThread != null)bgmThread.setStopped(true);
            new MusicThread("src/videos/game_over.wav").start();
        }
    }

    public void bullet(){
        if(musicUsed){
            new MusicThread("src/videos/bullet.wav").start();
        }
    }

    public void hit(){
        if(musicUsed){
            new MusicThread("src/videos/bullet_hit.wav").start();
        }
    }

    public void propEffect(AbstractProps prop){
        if(musicUsed){
            if(prop instanceof PropBomb){
                new MusicThread("src/videos/bomb_explosion.wav").start();
            }else {
                new MusicThread("src/videos/get_supply.wav").start();
            }
        }
    }




}
