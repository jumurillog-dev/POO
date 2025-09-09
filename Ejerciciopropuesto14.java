/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciopropuesto14;
import java.util.Scanner;
/**
 *
 * @author juanj
 */
public class Ejerciciopropuesto14 {

    public static void main(String[] args) {
        double numero,cuadrado,cubo;
        Scanner sc= new Scanner(System.in);
        System.out.println("ingrese un numero: ");
        numero = sc.nextDouble();
        cuadrado=calculos14.calcular_cuadrado(numero);
        cubo=calculos14.calcular_cubo(numero);
        
        System.out.println("Numero: " + numero);
        System.out.println("cuadrado: " + cuadrado);
        System.out.println("Cubo: " + cubo);
    }
}
