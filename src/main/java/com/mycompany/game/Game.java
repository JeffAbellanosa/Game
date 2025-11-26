/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.game;

import java.awt.EventQueue;

/**
 *
 * @author jefferson.abellanosa
 */
public class Game {

    public static void main(String[] args) {
        GameWindow myGame = new GameWindow();
        
        EventQueue.invokeLater(() -> {
            myGame.setVisible(true);
        });
    }
}
