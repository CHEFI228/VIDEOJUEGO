/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.videojuego;

/**
 *
 * @author luisa
 */
public class Mago implements MOVERSE,ATACAR,HECHIZO {
@Override
    public void Moverse(){
        System.out.println("El personaje mago se esta moviendo");
    }
@Override
    public void Atacar(){
        System.out.println("El personaje mago esta atacando");
    }
@Override
    public void lanzarHechizos(){
        System.out.println("El personaje mago utiliza hechizos");
    }
}