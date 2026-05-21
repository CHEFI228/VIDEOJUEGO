/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.videojuego;

/**
 *
 * @author luisa
 */
public class Tanque implements MOVERSE,ATACAR,ESCUDO {
@Override
    public void Moverse(){
        System.out.println("El personaje tanque se esta moviendo");
    }
@Override
    public void Atacar(){
        System.out.println("El personaje tanque esta atacando");
    }
@Override
    public void usarEscudo(){
        System.out.println("El personaje tanque utiliza su escudo para protegerse");
    }
}