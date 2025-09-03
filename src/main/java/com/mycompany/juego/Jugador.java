/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.juego;

//import java.awt.event.KeyEvent;

import java.awt.Image;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;


/**
 *
 * @author dev
 */
public class Jugador extends Figura{
    int alto = 50;
    int ancho = 30;
    public double vel_x, vel_y;
    public int velocidad = 1;
    public double vel_salto = 5;
    public Panel p;
    boolean enAire;
    int movVertical;// 0 - Piso, 1 - Ascendiendo / 2 - Descendiendo

    
    public Jugador(Panel p,int x, int y) {
        this.p = p;
        super.x = 10;
        super.y = 270;
        this.enAire = false;
        this.movVertical = 0;

        iniJug();
    }

  public void iniJug(){
      String path = new File("").getAbsolutePath();
      
      
     cargarImagen(path + "/res/SpriteG.gif");
     getImagenBounds();

     
  }
  
  public Rectangle getBounds(){
    return new Rectangle((int)x,(int)y, ancho,alto);
    }
  
  
  public void saltar(){
      if (getSaltando()) {
        if (getPiso()){
            this.enAire = true;
            this.movVertical = 1;
        } else {
            if (getSubiendo()){

               if (y>90){ 
                   this.enAire = true;
                   this.y-=vel_salto;
               }
               else {

                   this.y+=vel_salto;
                   this.movVertical = 2;
               }
            } else {
                if (y < 270){

                    this.y+=vel_salto;
                    }
                else {
                    this.enAire = false;
                    this.movVertical = 0;

                }
            }
        }
      }
      
   }
  
  public void setSiSaltando(){
      if (!this.enAire) this.enAire = true;
  }
  
  public void setNoSaltando(){
      if (this.enAire) this.enAire = false;
  }
  public boolean getSaltando(){
      return (this.enAire);
  }
  public int getmovVertical(){
      return (this.movVertical);
  }
  public void setmovVertical(int mov){
      this.movVertical = mov;
  }
  public boolean getSubiendo(){
      return (getSaltando() && movVertical == 1);
  }
  public boolean getBajando(){
      return (getSaltando() && movVertical == 2);
  }
  public boolean getPiso(){
      return (!getSaltando() && movVertical == 0);
  }
  public boolean permitirSalto(){
      boolean permitir=false;
      if(!getSaltando()) permitir = true;
      return permitir;
  }
   
}

  

