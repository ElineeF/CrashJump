/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.juego;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import com.mycompany.juego.TecladoInputs;
import com.mycompany.juego.Panel;
import javax.swing.JPanel;

/**
 *
 * @author dev
 */
public class Main {


    public static void main(String[] args) throws IOException {
        TecladoInputs Teclado = new TecladoInputs();
        String path = new File("").getAbsolutePath();
        System.out.println(path);
        new Game(); 
        //Leer fichero
        /*BufferedReader reader = new BufferedReader (new FileReader (path + "/config"));
        String sLinea = reader.readLine();

        while (sLinea != null)
        {       System.out.println("Linea: "+sLinea);
               
                int auxScore = Integer.parseInt(sLinea);
                System.out.println("Aux: "+auxScore);
                Teclado.setScore(auxScore);  
                sLinea = reader.readLine();
                //Enviado
                //int auxScore = Integer.parseInt(auxScore);
                     
        }
        
        reader.close();*/

    }
    public void escribir_config(int maxScore) throws IOException{
        String path = new File("").getAbsolutePath();
        PrintWriter fichEs = new PrintWriter(new BufferedWriter(new FileWriter(path + "/config")));
		 //PrintWriter fichEs = new PrintWriter(new BufferedWriter(new FileWriter("Fich1.txt",true)));
		
		fichEs.println(0);

		
		fichEs.close();
    }
    
    
    
}
