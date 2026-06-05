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
public class Algexercise6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int n;

        System.out.println("Dstos de entrada: Ingresar un número");
        n = Integer.parseInt(sc.nextLine());

        if (n <= 1) {
            System.out.println("No es primo: ");
        } else if (n == 2 || n == 3 || n == 5) {
            System.out.println("Es primo: ");
        } else if (n % 2 == 0 || n % 3 == 0 || n % 5 == 0) {
            System.out.println("No es primo: ");
        } else {
            System.out.println("Es primo");
        }
        sc.close();
    }

}
