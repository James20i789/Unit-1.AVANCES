/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package estructuradecisiva;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class progr009exercise14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        System.out.println("Datos de Salida");
        System.out.println("Ingresa la edad");
        int edad = sc.nextInt();

        if (edad < 0) {
            System.out.println("ERROR: Edad fuera de rango");
        } else if (edad <= 12) {
            System.out.println("Categoria: Niño");
        } else if (edad <= 17) {
            System.out.println("Categoria: Adolescente");
        } else if ( edad <= 30) {
            System.out.println("Categoria: Joven");
        } else if (edad <= 60) {
            System.out.println("Categoría: Adulto");
        } else if (edad > 60) {
            System.out.println("Categoria: Adulto Mayor");
        } else {
            System.out.println("ERROR: Edad fuera de rango");
        }
        sc.close();
    }

}
