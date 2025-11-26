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
public class MenuPanel extends JPanel{
    public MenuPanel(GameWindow window) {
        setLayout(new GridBagLayout());
        JButton startBtn = new JButton("Start Game");

        startBtn.addActionListener(e -> {
            window.showGame();
        });

        add(startBtn);
    }
}
