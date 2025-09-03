/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.juego;
import com.mycompany.juego.Panel;
import java.awt.Rectangle;
import java.io.File;
import java.util.Random;
import java.lang.Math;

/**
 *
 * @author dev
 */
public class Obs extends Figura{
    //Valores random
    Random random = new Random();
    public int velocidad = 7; 
    public Panel panel;
    int xIni;

    public Obs(int x, int y) {
       int randomX = random.nextInt(1300 + 1 - 1020) + 1020;
        super.x = x;
        super.y = 260;
        
        iniObs();
    }
    public void iniObs(){
        
      String path = new File("").getAbsolutePath();
      cargarImagen(path + "/res/Coche1.png");
      getImagenBounds();
    }
      public Rectangle getBounds(){
    return new Rectangle((int)x,(int)y, ancho,alto);
    }

    public void iniciar_mov(){
        if(x < -200){
            
            x = 1010;
            
      String path = new File("").getAbsolutePath(); 
      int randomImagen = random.nextInt(3 + 1) + 1;
       
      if (randomImagen == 1) cargarImagen(path + "/res/Coche1.png");
      else if (randomImagen == 2) cargarImagen(path + "/res/Coche2(1)(1).png");
      else if (randomImagen == 3) cargarImagen(path + "/res/Coche3.png");
            
        }
        x -= velocidad * Math.cos(0);
    }
    public void subirVelocidad(){
        this.velocidad++;
    }

}
