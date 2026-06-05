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
public class progr002copie1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int numero;
        
        System.out.println("Datos de entrada");
        System.out.println("Ingrese una edad: ");
        numero = Integer.parseInt(sc.nextLine());
        
        if (numero <= 12) {
            System.out.println("Datos de salida");
            System.out.println("Minino");
        } else {
            if (numero <= 17) {
                System.out.println("Datos de Salida");
                System.out.println("Adolescente");
            } else {
                if (numero <= 30) {
                    System.out.println("Datos de Salida");
                    System.out.println("Joven");
                } else {
                    if (numero <= 60) {
                        System.out.println("Datos de salida");
                        System.out.println("Adulto");
                    } else {
                        System.out.println("Datos de salida");
                        System.out.println("Adulto Mayor");

                        sc.close();
                    }
                }
            }
        }
    }
}
