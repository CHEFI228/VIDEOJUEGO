/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.videojuego;

/**
 *
 * @author luisa
 */
public class MAIN_V {
     public static void main(String[]args){
        Mago m = new Mago();
        m.Atacar();
        m.Moverse();
        m.lanzarHechizos();
        
    System.out.println("-----------");
    
        Tanque t = new Tanque();
        t.Atacar();
        t.Moverse();
        t.usarEscudo();
    }
}
