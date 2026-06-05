/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package GP4PRACTICE;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class progr00211 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la longitud del cateto 1: ");
        double cateto1 = scanner.nextDouble();

        System.out.println("Ingrese la longitud del cateto 2: ");
        double cateto2 = scanner.nextDouble();

        // Calcular la hipotenusa usando el teorema de Pitágoras
        double hipotenusa = Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2));
        
        System.out.println("Datos de Salida");
        System.out.println("La longitud de la hipotenusa es: " + hipotenusa);
        scanner.close();

    }

}
