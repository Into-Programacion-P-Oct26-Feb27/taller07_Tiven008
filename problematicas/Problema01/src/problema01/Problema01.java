/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

import java.util.Locale;
import java.util.Scanner;

public class Problema01 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        String nombreJugador;
        String posicionCampo;
        int edad;
        double estatura;
        String reporte = "Listado de Jugadores\n";
        String listaEdades = "Listado de Edades\n";
        int contador = 0;
        int sumaEdades = 0;
        double sumaEstaturas = 0;
        double promedioEdades;
        double promedioEstaturas;
        String salir;
        boolean ciclo = true;

        while (ciclo == true) {
            System.out.println("Ingrese el nombre del jugador");
            nombreJugador = entrada.nextLine();
            System.out.println("Ingrese la posicion en la que juega el jugador");
            posicionCampo = entrada.nextLine();
            System.out.println("Ingrese su edad");
            edad = entrada.nextInt();
            System.out.println("Ingrese su estatura");
            estatura = entrada.nextDouble();
            entrada.nextLine(); // limpia el Enter que queda en el buffer

            contador++;
            sumaEdades = sumaEdades + edad;
            sumaEstaturas = sumaEstaturas + estatura;

            reporte = String.format(Locale.US, "%s%d. %s -%s-, edad %d, estatura %.2f\n",
                    reporte, contador, nombreJugador, posicionCampo, edad, estatura);
            listaEdades = String.format("%s%d\n", listaEdades, edad);

            System.out.println("Desea salir del ciclo, ingrese si.");
            salir = entrada.nextLine();
            if (salir.equals("si")) {
                ciclo = false;
            }
        }

        promedioEdades = sumaEdades / contador;
        promedioEstaturas = sumaEstaturas / contador;

        System.out.printf("%s\n%s", reporte, listaEdades);
        System.out.printf(Locale.US, "Promedio de edades: %.1f\n", promedioEdades);
        System.out.printf(Locale.US, "Promedio de estaturas: %.2f\n", promedioEstaturas);
    }
}