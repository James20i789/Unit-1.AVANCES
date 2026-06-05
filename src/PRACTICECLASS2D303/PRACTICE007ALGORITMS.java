/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PRACTICECLASS2D303;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class PRACTICE007ALGORITMS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
                // Pedir un número al usuario, y así determinar si es par o impar

        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa un número: ");
        int numero = sc.nextInt();
        
        if (numero % 2 == 0) {
            System.out.println("El número es par");
        } else {
            System.out.println("El número es impar");
            
        }
        
        sc.close();
    }
    
}
