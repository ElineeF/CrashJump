/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.juego;


import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Ventana extends JFrame{
  public JFrame vent;
  public JPanel panel;
  public JButton ver_score;
    public Ventana(Panel panel){
        vent = new JFrame();
        vent.setResizable(false);
        vent.setBackground(Color.yellow);
        vent.setTitle("CRASH JUMP");
        vent.setDefaultCloseOperation(vent.EXIT_ON_CLOSE);
        vent.add(panel);
        vent.setLocationRelativeTo(null); 
        vent.pack();
        vent.setVisible(true);
    }
}
