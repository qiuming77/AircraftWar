package edu.hitsz.Dao;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PlayerDaoImplFile implements PlayerDao {

    private List<Player> players = new ArrayList<>(); // 初始化 players 列表

    private String fileName = "players.dat"; // 设置默认文件名
    public PlayerDaoImplFile(int Mode)throws ClassNotFoundException{
        if (Mode == 0){
            fileName = FileName.EAZY_PLAYER_DATA;
        }else if (Mode == 1){
            fileName = FileName.SIMPLE_PLAYER_DATA;
        }else if (Mode == 2){
            fileName = FileName.HARD_PLAYER_DATA;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            Object obj = null;
            while ((obj = ois.readObject()) != null) {
                players.add((Player)obj);
            }
            ois.close();
        }catch (IOException e) {
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        }
    }


    @Override
    public List<Player> getAllPlayers() {
        return players;
    }

    @Override
    public void updatePlayer() throws IOException {
        // 使用 Collections.sort() 进行排序
        Collections.sort(players, Comparator.comparingInt(Player::getScore).reversed());

        // 更新玩家排名
        for (int i = 0; i < players.size(); i++) {
            players.get(i).setRank(i + 1);
        }
    }

    @Override
    public void deletePlayer(int row) {
        this.players.remove(row);

    }

    @Override
    public void addPlayer(Player player) {
        this.players.add(player);
    }

    @Override
    public void writeData() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            for (Player player : players) {
                oos.writeObject(player);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void readData() {
        if (players.isEmpty()) {
            System.out.println("No players in the list.");
            return;
        }

        for (Player player : players) {
            System.out.println(player.getData());
        }
    }

}
