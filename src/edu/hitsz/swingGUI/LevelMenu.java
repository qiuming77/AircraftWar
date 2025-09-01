package edu.hitsz.swingGUI;

import edu.hitsz.application.game.EasyGame;
import edu.hitsz.application.game.Game;
import edu.hitsz.application.Main;
import edu.hitsz.application.game.HardGame;
import edu.hitsz.application.game.NormalGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LevelMenu {

    private JButton hard;
    private JPanel LevelChoice;
    private JPanel Menu;
    private JButton easy;
    private JButton normal;
    private JPanel Music;
    private JComboBox<String> on_off;
    private JLabel Label;

    private boolean musicUsed = true;

    private int EASY_MODE = 0;
    private int SIMPLE_MODE = 1;
    private int HARD_MODE = 2;

    public class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel(Image backgroundImage) {
            this.backgroundImage = backgroundImage;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
        }
    }

    public LevelMenu() {
        // Create the buttons and combo box
        easy = createCustomButton("简单模式");
        normal = createCustomButton("普通模式");
        hard = createCustomButton("困难模式");
        on_off = new JComboBox<>(new String[]{"开", "关"});
        Label = new JLabel("音效:");

        // Set up action listeners
        easy.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addGameCard(EASY_MODE);
            }
        });

        normal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addGameCard(SIMPLE_MODE);
            }
        });

        hard.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addGameCard(HARD_MODE);
            }
        });

        on_off.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (on_off.getSelectedItem().equals("关")) {
                    musicUsed = false;
                } else {
                    musicUsed = true;
                }
            }
        });

        // Load the background image
        Image backgroundImage = new ImageIcon("src/images/AircraftWar.png").getImage();
        Menu = new BackgroundPanel(backgroundImage);
        Menu.setLayout(new GridBagLayout());

        // Add buttons and combo box to the layout
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20); // Increase spacing for larger buttons
        gbc.gridx = 0;

        gbc.gridy = 0;
        Menu.add(easy, gbc);

        gbc.gridy = 1;
        Menu.add(normal, gbc);

        gbc.gridy = 2;
        Menu.add(hard, gbc);

        gbc.gridy = 3;
        JPanel musicPanel = new JPanel();
        musicPanel.setOpaque(false);
        musicPanel.add(Label);
        musicPanel.add(on_off);
        Menu.add(musicPanel, gbc);
    }

    private JButton createCustomButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                // Set transparency
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f)); // Set button transparency
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30); // Rounded corners with radius 30
                g2.dispose();

                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getForeground());
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30); // Rounded corners with radius 30
            }

            @Override
            public void updateUI() {
                setUI(new javax.swing.plaf.basic.BasicButtonUI());
            }
        };

        button.setPreferredSize(new Dimension(150, 60)); // Set preferred size for larger buttons
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setForeground(Color.BLACK);
        return button;
    }

    private void addGameCard(int gameMode) {
        Game game;
        if (gameMode == EASY_MODE) {
            game = new EasyGame(musicUsed, gameMode);
            actionGame(game);
        } else if (gameMode == SIMPLE_MODE) {
            game = new NormalGame(musicUsed, gameMode);
            actionGame(game);
        } else if (gameMode == HARD_MODE) {
            game = new HardGame(musicUsed, gameMode);
            actionGame(game);
        }
    }

    private void actionGame(Game game) {
        game.action();
        Main.cardPanel.add(game);
        Main.cardLayout.last(Main.cardPanel);
    }

    public JPanel getMainPanel() {
        return Menu;
    }
}
