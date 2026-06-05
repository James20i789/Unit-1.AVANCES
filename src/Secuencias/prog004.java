/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Secuencias;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class prog004 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner leer = new Scanner(System.in);
        int a, b;
        
        System.out.print("Prog004.java ");
        System.out.println("**************\n");
        System.out.println("Ingrese valor de a: ");
        a = Integer.parseInt(leer.nextLine());
        
        System.out.println("Ingrese valor de b: ");
        b = Integer.parseInt(leer.nextLine());
        
        a = a + 2;
        b = (a + b) / a;
        b = (b * a) + (a / b);
        System.out.println("DATOS DE SALIDA");
        System.out.println("Resultado : b" + b);
        leer.close();

    }

}
