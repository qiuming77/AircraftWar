package edu.hitsz.swingGUI;

import edu.hitsz.Dao.Player;
import edu.hitsz.Dao.PlayerDaoImplFile;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.EOFException;
import java.io.IOException;

public class ScoreTable {
    private JPanel mainPanel;
    private JPanel topPanel;
    private JPanel bottomPanel;
    private JScrollPane tableScrollPanel;
    private JTable scoreTable;
    private JLabel headerLabel;
    private JButton deleteButton;


    private String[][] tableData(int gameMode){
        try {
            PlayerDaoImplFile PDIF = new PlayerDaoImplFile(gameMode);
            String[][] Data = new String[PDIF.getAllPlayers().size()][];
            PDIF.updatePlayer();
            for(Player player:PDIF.getAllPlayers()){
                Data[player.getRank()-1]= player.getData().split("_");
            }
            return  Data;

        }catch (EOFException e){
        }catch (IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
        return null;
    }

    public ScoreTable(int gameMode){
        String[] columnName = {"排名","姓名","得分","时间"};
        System.out.println("1");
        DefaultTableModel model = new DefaultTableModel(this.tableData(gameMode),columnName){
            @Override
            public boolean isCellEditable(int row,int col){return false;}
        };
        System.out.println("2");
        scoreTable.setModel(model);
        tableScrollPanel.setViewportView(scoreTable);

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = scoreTable.getSelectedRow();
                System.out.println(row);
                int result = JOptionPane.showConfirmDialog(deleteButton,"是否确定删除？");
                if(JOptionPane.YES_NO_OPTION == result && row != -1){
                    model.removeRow(row);
                    try {
                        System.out.println("3");
                        PlayerDaoImplFile PDIF = new PlayerDaoImplFile(gameMode);
                        PDIF.deletePlayer(row);
                        PDIF.updatePlayer();
                        PDIF.writeData();
                        System.out.println("4");
                    }catch (IOException | ClassNotFoundException e1){
                        e1.printStackTrace();
                    }
                }
            }
        });

        if (gameMode == 0){
            headerLabel.setText("简单模式排行榜");
        }else if (gameMode == 1){
            headerLabel.setText("普通模式排行榜");
        }else if (gameMode == 2){
            headerLabel.setText("困难模式排行榜");
        }




    }

    public JPanel getMainPanel(){return mainPanel;}

}
