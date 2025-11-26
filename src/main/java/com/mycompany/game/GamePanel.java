/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements ActionListener {

    private GameWindow window;

    public GamePanel(GameWindow window) {
        this.window = window;

        setFocusable(true);
        requestFocusInWindow();


        // ESC KEY LISTENER
        setupKeyBindings();
    }

    private void setupKeyBindings() {
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("ESCAPE"), "pause");
        getActionMap().put("pause", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                window.showPause(); // switch to pause panel
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawString("Game Running... Press ESC to pause", 50, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // update your game state here
        repaint();
    }

    public void restartGame() {
        // Reset any game variables here
        // e.g. player positions, score, enemies etc.
    }

    public void resumeGame() {
        requestFocusInWindow();
    }
}
