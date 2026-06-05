/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package estructuradecisiva;

import java.util.Scanner;

/**
 *
 * @author James Ríos
 */
public class progr002copie {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // En esta variable, en la condición doble, pide encontrar el rango de aprobados y desaprobados
        Scanner sc = new Scanner(System.in);
        double numero;
        
        System.out.println("Datos de entrada");
        System.out.println("Ingrese una nota: ");
        numero = Double.parseDouble(sc.nextLine());
        
        if (numero > 100) {
            System.out.println("Datos de salida");
            System.out.println("FUERA DE RANGO");

        } else {
            if (numero >= 78) {
                System.out.println("Datos de salida");
                System.out.println("APROBADOS");
            } else {
                System.out.println("Datos de salida");
                System.out.println("DESAPROBADOS");

            }

            sc.close();
        }

    }
}
