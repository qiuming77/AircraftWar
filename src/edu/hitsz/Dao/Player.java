package edu.hitsz.Dao;

import java.io.Serializable;

public class Player implements Serializable {
    private String name;
    private int rank;
    private int score;
    private String time;

    public Player(){};
    public Player(String name,int rank,int score,String time){
        this.name=name;
        this.rank=rank;
        this.score=score;
        this.time=time;
    }

    public String getName() {
        return name;
    }

    public int getRank() {
        return rank;
    }

    public int getScore() {
        return score;
    }

    public String getTime() {
        return time;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getData(){
        return "第"+rank+"名_"+name+"_"+score+"_"+time;
    }
}
