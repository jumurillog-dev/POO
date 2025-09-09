/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicioresuelto4;

/**
 *
 * @author juanj
 */
public class Calculosdeedades {
    static double calculo_edalberto(double edjuan){
        double edalberto=2*(edjuan/3);
        return edalberto;
    }
     static double calculo_ana(double edjuan){
        double edana=4*(edjuan/3);
        return edana;
     } 
      static double calculo_mama(double edjuan, double edalberto, double edana){
        double edmama= edjuan + edana + edalberto;
        return edmama;
      }
}
    
    
