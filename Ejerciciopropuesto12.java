/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciopropuesto12;
import java.util.Scanner;
/**
 *
 * @author juanj
 */
public class Ejerciciopropuesto12 {

    public static void main(String[] args) {
        double horas, retencion, valor_hora, salario_bruto, salario_neto;
        Scanner sc= new Scanner(System.in);
        System.out.println("ingrese las horas trabajadas: ");
        horas = sc.nextDouble();
        System.out.println("ingrese el valor por hora: ");
        valor_hora = sc.nextDouble();
        System.out.println("ingrese el porcentaje de retencion: ");
        retencion = sc.nextDouble();
        salario_bruto= Calculos12.calculo_salariobruto(horas, valor_hora);
        retencion= Calculos12.calculo_porc_retención(retencion);
        double retencion_fuente = Calculos12.calculo_retención(salario_bruto, retencion);
        salario_neto = Calculos12.calculo_salario_neto(salario_bruto, retencion_fuente);
        System.out.println("Salario Bruto: " + salario_bruto);
        System.out.println("Retencion en la fuente: " + retencion_fuente);
        System.out.println("Salario  neto: " + salario_neto);
    }
}
