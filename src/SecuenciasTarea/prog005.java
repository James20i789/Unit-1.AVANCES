/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package SecuenciasTarea;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class prog005 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int a, b, c;
        
        System.out.println("Datos de entrada");
        System.out.print("a: ");
        a = leer.nextInt();
        System.out.print("b: ");
        b = leer.nextInt();
        System.out.print("c: ");
        c = leer.nextInt();

        a = ((a + b + c) * b) % c;
        b = (b + c + 4) / b * c;
        c = ((a + b + c + 4) / 2) % 2;
        c = a + b + c;
        System.out.println("Datos de salida");
        System.out.println("c= " + c);
        leer.close();   

    }

}
