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
public class progr006 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner leer = new Scanner(System.in);
        int a, b, c, d;
        
        System.out.println("Datos de entrada");
        System.out.print("a: ");
        a = leer.nextInt();
        System.out.print("b: ");
        b = leer.nextInt();
        System.out.print("c: ");
        c = leer.nextInt();
        System.out.println("d: ");
        d = leer.nextInt();

        a = ((a * b) - (b * c)) * c;
        b = (a + b) * (b + c) * (c + d) / 3;
        c = ((c + a + d + b) * 3) % d;
        d = a + b + c;

        System.out.println("Datos de salida");
        System.out.println("d= " + d);
        leer.close();

    }

}
