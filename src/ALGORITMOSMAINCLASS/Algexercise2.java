/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ALGORITMOSMAINCLASS;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Algexercise2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.println("Ingrese un número entero: ");
        //DATOS DE ENTRADA
        numero = sc.nextInt();

        if (numero > 0) {
            System.out.println("El número" + numero + "es positivo: ");
        } else if (numero < 0) {
            System.out.println("El numero" + numero + "es negativo: ");
        } else {
            System.out.println("El numero es cero");
        }
        sc.close();
    }

}
