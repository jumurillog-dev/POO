/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicioresuelto4;

/**
 *
 * @author juanj
 */
public class Ejercicioresuelto4 {

    public static void main(String[] args) {
    double edjuan=9;
    double edalberto = Calculosdeedades.calculo_edalberto(edjuan);
    double edana=Calculosdeedades.calculo_ana(edjuan);
    double edmama= Calculosdeedades.calculo_mama(edjuan, edalberto, edana);
    System.out.println("Juan: "+ edjuan);
    System.out.println("Ana: " + edana);
    System.out.println("Alberto: " + edalberto);
    System.out.println("Mama: " + edmama);
    }
}
