/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.juego;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 *
 * @author dev
 */
public class TecladoInputs implements KeyListener{
    private Panel panel;
    private int x_j;
    private int y_j;
    private Jugador j = new Jugador(panel, x_j, y_j);
    static private boolean mover;
    int score_jump;
    int maxScore;
    
    

    public TecladoInputs(Panel panel_juego){
        this.panel = panel_juego;
    }
    public TecladoInputs(){
        //Vacio, para crear objeto sin panel solamente
    }
    
    public static void verificar(boolean a){
        mover = a;
    }
    public void setScore(int auxScore){
        //System.out.println("Linea: " + auxScore);
        this.maxScore = auxScore;
        //System.out.println("Auxiliar: " + auxScore);
        //System.out.println("De clase: " + this.maxScore);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
      
          int key = e.getKeyCode();

          if ((key == KeyEvent.VK_SPACE || key == KeyEvent.VK_UP|| panel.jug.getSaltando())) {
             
              if (panel.jug.permitirSalto()){
                  //System.out.println("Permitir salto:" + this.maxScore);
                  maxScore = this.maxScore;
                  
                    panel.jug.setSiSaltando();
                    panel.jug.setmovVertical(1);
                    panel.jug.saltar();

                   if (mover){
                    score_jump += 3;
                    panel.score.setText(String.valueOf("SCORE: " + score_jump));
                    int cont = 0;
                    cont++;
                    
                   if (score_jump > /*10 || score_jump > 20 || score_jump > 30*/ cont*70 && panel.obst.velocidad <= 10) this.panel.obst.subirVelocidad();
                   
                   //if(score_jump > maxScore){ 
                   //this.maxScore = score_jump;
                   //panel.maxScore.setText(String.valueOf("SCORE: " + this.maxScore));
                   //System.out.println("Esto es dentro del if:" + this.maxScore);
                   //Escribir_config(maxScore);
                    }
                   }
                  }
                }
    @Override
    public void keyReleased(KeyEvent e) {
    }
          
}

           
         


          
            
        
    

 
    

