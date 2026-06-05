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
public class Algexercise4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int situacionNumerica;

        System.out.println("Ingrese la situación númerica (0-100): ");
        situacionNumerica = sc.nextInt();

        if (situacionNumerica >= 98 && situacionNumerica <= 100) {
        } else if (situacionNumerica >= 80 && situacionNumerica <= 89) {
        } else if (situacionNumerica >= 70 && situacionNumerica <= 79) {
        } else if (situacionNumerica >= 60 && situacionNumerica <= 69) {
        } else if (situacionNumerica >= 0 && situacionNumerica <= 59) {
        } else {
            System.out.println("calificación válida");
        }
        System.out.println("Situación Numerica: " + situacionNumerica);
        sc.close();
    }

}
