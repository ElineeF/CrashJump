/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.juego;
import java.io.IOException;
/**
 *
 * @author dev
 */
public class Game implements Runnable{
    //ventana de juego
    private Ventana vent_juego;
    private Panel panel;
    private Thread Th;
    private final int FPS_SET = 120;
    
    public Game() throws IOException{
        panel = new Panel();
        vent_juego = new Ventana(panel);
        panel.requestFocus();
        startLoop();
        
    }
    
    private void startLoop(){
        Th = new Thread(this);
        Th.start();
    }

    @Override
    public void run() {
        
        double timePerFrame = 1000000000.0 / FPS_SET;
        long ultFrame = System.nanoTime();
        long now = System.nanoTime(); //Devuelve valor de tiempo en nanosegundos
        int frames = 0;
        long ultCheck = System.currentTimeMillis();
        
        
        while(true){
          now = System.nanoTime();
          if(now - ultFrame >= timePerFrame){
              panel.repaint();
              ultFrame = now;
              frames++;
          }
          
          
        if (System.currentTimeMillis() - ultCheck >= 1000){
            ultCheck = System.currentTimeMillis();
            //System.out.println("FP " + frames);
            frames=0;
        }
          
          
        }
        
        
        
    }
    
}
