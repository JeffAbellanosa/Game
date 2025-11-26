/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author jefferson.abellanosa
 */
public class GameWindow extends JFrame{
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    private GamePanel gamePanel;
    private MenuPanel menuPanel;
    private PausePanel pausePanel;
    
    public GameWindow(){
        setTitle("My Game");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        gamePanel = new GamePanel(this);
        menuPanel = new MenuPanel(this);
        pausePanel = new PausePanel(this, gamePanel);
        
        mainPanel.add(gamePanel, "game");
        mainPanel.add(menuPanel, "menu");
        mainPanel.add(pausePanel, "pause");
        
        // initial screen upon starting
        cardLayout.show(mainPanel, "menu");
        
        add(mainPanel);
    }
    
    public void showMenu() {
        cardLayout.show(mainPanel, "menu");
    }
    
    public void showGame() {
        cardLayout.show(mainPanel, "game");
    }
    
    public void showPause() {
        cardLayout.show(mainPanel, "pause");
    }
}
