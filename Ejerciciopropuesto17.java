/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciopropuesto17;
import java.util.Scanner;
/**
 *
 * @author juanj
 */
public class Ejerciciopropuesto17 {

    public static void main(String[] args) {
        double radio;
        Scanner sc= new Scanner(System.in);
        System.out.println("ingrese el radio: ");
        radio = sc.nextDouble();
        double area= calculo17.calcular_area(radio);
        double long_circ= calculo17.calcular_longcic(radio);
        System.out.println("Area: " + area);
        System.out.println("longitud de circunferencia: " + long_circ);
    }
}
