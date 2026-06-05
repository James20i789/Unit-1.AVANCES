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
public class PRACTICE006ALGORITMS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Mayor o menor, Escribe un programa que pida un número y diga si es mayor o menor que 10.
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese un número");
        int número = sc.nextInt();

        if (número > 10) {
            System.out.println("El número es mayor que 10");
        } else if (número < 10) {
            System.out.println("El numero es menor que 10");

        } else {
            System.out.println("El número es igual a 10");
        }
        sc.close();

    }

}
