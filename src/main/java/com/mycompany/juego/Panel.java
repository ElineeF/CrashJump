/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.juego;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import javax.swing.JPanel;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;


public class Panel extends JPanel{
    public boolean enjuego = true;
    public int vueltas;
    public final int P_Ancho = 900; 
    public final int P_Largo = 500;
    //Clase Jugador
    public Jugador jug = new Jugador(this,0,0);
    public final int J_Largo = 50; 
    public final int J_Ancho = 30;
    public Jugador rect = new Jugador(this,0,0);
    //Clase Obs
    public Obs obst = new Obs(1000/*initObs()*/,200);
    public final int O_Largo = 70; 
    public final int O_Ancho = 30;
    int aux;
    //Rectangle
    Rectangle r0;
    Rectangle r1;
    Rectangle r2;
    //Componentes
    JTextField score;
    JTextField maxScore;
    int score_n;
    int maxScore_n;
    JButton reintentar;
    //Fondo
    Image Fondo;
    int ancho;
    int alto;
    //boton
    JButton reiniciar;
    ActionListener l;
    //Graphics
    Graphics s;

    public Panel(){
  
     addKeyListener(new TecladoInputs(this));
     setPanelSize();
     setLayout(null);
     score = new JTextField();
     maxScore = new JTextField();
     score.setEditable(false);
     score.setText("SCORE: " + score_n);
     score.setBorder(null);
     score.setOpaque(false);
     score.setFont(new Font("SansSerif",Font.BOLD,30));
     score.setBorder(new TitledBorder("Tu puntaje"));
     score.setForeground(Color.MAGENTA);
     score.setBounds(350,400,190,80);
     
     //Imagen de fondo
     String path = new File("").getAbsolutePath(); 
     
      
      
     cargarFondo(path + "/res/Fondo0.gif");
     getFondoBounds();
     
     //Record Score
     /*maxScore = new JTextField();
     maxScore.setEditable(false);
     maxScore.setText("SCORE: " + maxScore_n);
     maxScore.setBorder(null);
     maxScore.setOpaque(false);
     maxScore.setFont(new Font("SansSerif",Font.BOLD,30));
     maxScore.setBorder(new TitledBorder("RECORD"));
     maxScore.setForeground(Color.MAGENTA);
     maxScore.setBounds(600,400,190,80);*/

     
     add(score);
     //add(maxScore);


    }

    
    public void setPanelSize(){
        setPreferredSize(new Dimension(P_Ancho, P_Largo));
    }
    

    public void paintComponent(Graphics g){
        
        super.paintComponent(g);
        g.drawImage(getFondo(), getX(), getY(), null);
        g.setColor(Color.black);
        g.fillRect(0, 320, 1000, 180);
        if (enjuego) {
            
            g.drawImage(jug.getImagen(),(int)jug.getX(), (int)jug.getY()-30 , null);
            revColisiones();
            jug.saltar();
            TecladoInputs.verificar(enjuego);
            
            
        }
        else {
            juegoTerminado(g);
            
        }
        
        g.drawImage(obst.getImagen(), (int)obst.getX(), (int)obst.getY(), null);
        obst.iniciar_mov();
    }
    public void setJuego(boolean a){
        this.enjuego = a;
    }

    public void activarSalto(){
        jug.saltar();
        
    }
    public void juegoTerminado(Graphics g){
        String mensaje = "JUEGO TERMINADO";
        Font letra = new Font("Helvetica", Font.BOLD,40);
       /* JButton reiniciar = new JButton("VOLVER A JUGAR");
        reiniciar.setBounds(650, 400, 170, 70);
        reiniciar.setBackground(Color.BLACK);
        reiniciar.setForeground(Color.MAGENTA);
        reiniciar.setFont( new Font("Helvetica", Font.BOLD, 13));
        reiniciar.addActionListener(l);
        add(reiniciar); */
        g.setColor(Color.WHITE);
        g.setFont(letra);
        g.drawString(mensaje, P_Largo / 2, P_Largo / 2); 
        
    }

     public void revColisiones(){
         r0 = new Rectangle();
         r0.setBounds((int)jug.getX(), (int)jug.getY()-30, 70, 80);
         //g.drawImage(jug.getImagen(),(int)jug.getX(), (int)jug.getY()-30 , null);
         //r1 = obst.getBounds();
         //primer rect
         r1 = new Rectangle();
         r1.setBounds((int)obst.getX() + 70, (int)obst.getY() + 10,100,40);
         //segundo rect
         r2 = new Rectangle();
         r2.setBounds((int)obst.getX() + 10, (int)obst.getY() + 30,200,40);
         
            if (r0.intersects(r1) || r0.intersects(r2)) enjuego = false;
  
        
     }
     
     public void getFondoBounds(){ 
        ancho = Fondo.getWidth(null);
        alto = Fondo.getHeight(null);
        
    }
    
    public void cargarFondo(String nombreImg){ 
        ImageIcon ii = new ImageIcon(nombreImg);
        Fondo = ii.getImage();                   
    }
    
    public Image getFondo(){ 
        return Fondo;
    }

		
     
}


