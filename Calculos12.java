/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopropuesto12;

/**
 *
 * @author juanj
 */
public class Calculos12 {
    static double calculo_salariobruto(double horas, double valor_hora){
    double salario_bruto=horas * valor_hora;
    return salario_bruto;
    }
    static double calculo_porc_retención(double retencion){
    double porc_retencion=retencion/100;
    return porc_retencion;
    }
    static double calculo_retención(double salario_bruto, double porc_retencion){
    double retencion_fuente=porc_retencion * salario_bruto;
    return retencion_fuente;
    }
    static double calculo_salario_neto(double salario_bruto, double retencion_fuente){
    double salario_neto= salario_bruto - retencion_fuente;
    return salario_neto;
    }
}
