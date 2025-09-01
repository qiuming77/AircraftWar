package edu.hitsz.Dao;

import java.io.File;
import java.io.IOException;
import java.util.List;

public interface PlayerDao {
    public List<Player> getAllPlayers();
    public void updatePlayer()throws IOException;
    public void deletePlayer(int row);
    public void addPlayer(Player player);
    public void writeData()throws IOException;
    public void readData();
//    public void loadData()throws IOException,ClassNotFoundException;
}
