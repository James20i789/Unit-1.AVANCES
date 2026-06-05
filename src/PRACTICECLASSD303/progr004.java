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
public class progr004 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // SACAR 3 NOTAS Y UN PROMEDIO FINAL, CON PROMEDIO MAYOR DE 13 APRUEBA Y EL RESTO NO
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa la primera nota: ");
        double nota1 = sc.nextDouble();

        System.out.print("Ingresa la segunda nota: ");
        double nota2 = sc.nextDouble();

        System.out.print("Ingresa la tercera nota: ");
        double nota3 = sc.nextDouble();
        
        // LA  FORMULA A REALIZAR
        double promedio = (nota1 + nota2 + nota3) / 3;

        if (promedio > 13) {
            System.out.println("Aprobado. Promedio: " + promedio);
        } else {
            System.out.println("Desaprobado. Promedio: " + promedio);
        }

        sc.close();
    }
}
