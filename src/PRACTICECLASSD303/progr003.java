/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PRACTICECLASSD303;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class progr003 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
                // Ingresa un número, y que de ese número te saque resultados, tanto positivos y negativos, como cero

        Scanner sc = new Scanner(System.in);
        double numero;
        
        System.out.println("Ingresa un numero: ");
        numero = Double.parseDouble(sc.nextLine());
        

        if (numero > 0) {
            System.out.println("El número es positivo");
        } else {
            if (numero < 0) {
                System.out.println("El número es negativo");
            } else {
                if (numero <= 0) {
                    System.out.println("El numero es cero");
                } else {
                    sc.close();
                }
            }
        }
    }

}
