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
public class Algexercise21neutro {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int number;

        System.out.println("Numero: ");
        number = Integer.parseInt(sc.nextLine());

        if (number > 0) {
            System.out.println("Resultado: Poitivo");
        } else {
            if (number > 0) {
                System.out.println("Resultado: Negativo");
            } else {
                System.out.println("Resultado: Neutro");
            }
        }
        sc.close();
    }

}
