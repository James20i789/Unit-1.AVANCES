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
public class progr006exercise11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int number;
        
        System.out.println("Datos de entrada");
        System.out.println("Numero: ");
        number = Integer.parseInt(sc.nextLine());

        if (number > 0) {
            System.out.println("Datos de salida");
            System.out.println("Resultado: Poitivo");
        } else {
            if (number > 0) {
                System.out.println("Datos de salida");
                System.out.println("Resultado: Negativo");
            } else {
                 System.out.println("Datos de Salida");
                System.out.println("Resultado: Neutro");
            }
        }
        sc.close();
    }
}
