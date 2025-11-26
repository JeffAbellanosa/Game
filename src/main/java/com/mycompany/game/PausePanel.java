/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PausePanel extends JPanel {
    
    GameWindow window;
    GamePanel gamePanel;

    public PausePanel(GameWindow window, GamePanel gamePanel) {
        setLayout(new GridBagLayout());
        
        this.window = window;
        this.gamePanel = gamePanel;

        JButton resumeBtn = new JButton("Resume");
        JButton restartBtn = new JButton("Restart");
        JButton menuBtn = new JButton("Main Menu");

        resumeBtn.addActionListener(e -> {
            window.showGame();
            gamePanel.resumeGame();
        });

        restartBtn.addActionListener(e -> {
            gamePanel.restartGame();
            window.showGame();
            gamePanel.resumeGame();
        });

        menuBtn.addActionListener(e -> {
            window.showMenu();
        });

        add(resumeBtn);
        add(restartBtn);
        add(menuBtn);
        
        setupKeyBindings();
    }
    
    private void setupKeyBindings(){
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("ESCAPE"), "unpause");
        getActionMap().put("unpause", new AbstractAction(){
            @Override
            public void actionPerformed(ActionEvent e){
                window.showGame();
                gamePanel.resumeGame();
            }
        });
    }
}
