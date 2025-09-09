/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicioresuelto5;
import java.util.Scanner;
/**
 *
 * @author juanj
 */
public class Ejercicioresuelto5 {

    public static void main(String[] args) {
        double suma, x, y;
        Scanner scanner= new Scanner(System.in); 
        System.out.print("Ingresa un valor para suma: ");
        suma= scanner.nextDouble();
        System.out.print("Ingresa un valor para x: ");
        x= scanner.nextDouble();
        System.out.print("Ingresa un valor para y: ");
        y= scanner.nextDouble();
        suma = Calculos5.calcular_suma(suma, x);
        x= Calculos5.calcular_x(x, y);
        suma= suma + x/y;        
        System.out.print("El valor de suma es: " + suma);
    }
}
