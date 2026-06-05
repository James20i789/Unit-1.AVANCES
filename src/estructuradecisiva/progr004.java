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
public class progr004 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        double a, b, c;
        
        System.out.println("Datos de salida");
        System.out.println("MEDIDA 1: ");
        a = Double.parseDouble(sc.nextLine());
        System.out.println("MEDIDA 2: ");
        b = Double.parseDouble(sc.nextLine());
        System.out.println("MEDIDA 3: ");
        c = Double.parseDouble(sc.nextLine());

        if (a == b && b == c) {
            System.out.println("Datos de salida");
            System.out.println("Es un triangulo equilatero");
        } else {
            if (a == b || b == c || a == c) {
                 System.out.println("Datos de Salida");
                System.out.println("Es un triangulo isóseceles");
            } else {
                 System.out.println("Datos de Salida");
                System.out.println("Es un triángulo escaleno");
               
            }
        }
         sc.close();
    }

}
