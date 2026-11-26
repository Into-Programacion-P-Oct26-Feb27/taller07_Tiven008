/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;

import java.util.Locale;

public class Problema04 {

    public static void main(String[] args) {
        int posicion = 1;
        int denominador = 1;
        int signo = 1;
        double termino;
        double suma = 0;
        String reporte = "";

        while (posicion <= 8) {
            termino = signo / denominador;
            suma = suma + termino;

            if (posicion == 1) {
                reporte = String.format("%s1", reporte);
            }else{
                if (signo == 1) {
                reporte = String.format("%s + 1/%d", reporte, denominador);
            }else{
                reporte = String.format("%s - 1/%d", reporte, denominador);
            }
        }
            denominador = denominador + 2;
            signo = signo * -1;
            posicion = posicion + 1 ;
        }

        System.out.printf("%s\n", reporte);
    }
}