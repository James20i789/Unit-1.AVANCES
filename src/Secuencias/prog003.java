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
public class prog003 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int a, b;
        
        System.out.println("DATOS DE ENTRADA");
        System.out.print("a: ");
        a = leer.nextInt();
        
        System.out.print("b: ");
        b = leer.nextInt();

        a = a + 2;
        b = (a + b) / a;
        b = (b * a) + (a / b);

        System.out.println("DATOS DE SALIDA");
        System.out.println("Resultado : b" + b);
        leer.close();

    }

}
