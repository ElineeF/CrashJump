/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.juego;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Figura {
    public double x;
    public double y;
    protected int ancho;
    protected int alto;
    protected int anchito;
    protected boolean visible;
    protected Image image;
    public Figura() { 
        visible = true;
    }
    public void getImagenBounds(){ 
        ancho = image.getWidth(null);
        alto = image.getHeight(null);
        
    }
    
    public void cargarImagen(String nombreImg){ 
        ImageIcon ii = new ImageIcon(nombreImg);
        image = ii.getImage();                   
    }
           
      
    public Image getImagen(){ 
        return image;
    }
    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }
    
    public boolean esVisible(){
        return visible;
    }
    public void setVisible(boolean visible){
        this.visible = visible;
        }
}
    

