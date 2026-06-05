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
public class Algexercise1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int numero;
        
        //DATOS DE ENTRADA
        System.out.println("INGRESAME UN NUMERO ENTERO");
        numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("El numero " + numero + " es par: ");
        } else {
            System.out.println("El numero" + numero + " es impar: ");
        }
        sc.close();
    }

}
