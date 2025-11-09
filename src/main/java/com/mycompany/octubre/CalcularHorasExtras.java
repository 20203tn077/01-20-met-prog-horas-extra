/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.octubre;

/**
 *
 * @author rcg
 */
import java.util.Scanner;
public class CalcularHorasExtras {
    public static void main(String args[]) {
        Scanner scan = new Scanner (System.in);
        int horasTrabajadas, horasDobles, horasTriples = 0;
        double salarioPorHora, dineroHorasExtras, salarioSemanal;
        final int HORAS_EXTRAS1 = 2, HORAS_EXTRAS2 = 3;
        System.out.println("¿Cuántas horas has trabajado esta semana?");
        horasTrabajadas = scan.nextInt();
        System.out.println("¿Cuánto ganas por hora?");
        salarioPorHora = scan.nextDouble();
        if (horasTrabajadas <= 40) {
            salarioSemanal = salarioPorHora * horasTrabajadas;
        } else {
            if (horasTrabajadas > 48) {
                horasTriples = horasTrabajadas - 48;
            }
            horasDobles = horasTrabajadas - 40 - horasTriples;
            dineroHorasExtras = (salarioPorHora * horasDobles * HORAS_EXTRAS1) + (salarioPorHora * horasTriples * HORAS_EXTRAS2);
            salarioSemanal = (40 * salarioPorHora) + dineroHorasExtras;
        }  
        System.out.println("Tu salario de esta semana es de $"+ salarioSemanal);
    }
}
