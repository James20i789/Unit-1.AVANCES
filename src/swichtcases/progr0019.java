/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package swichtcases;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class progr0019 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Swichts cases
        Scanner sc = new Scanner (System.in);
        int dia;
        
        System.out.println("Ingresa el número de día: ");
        dia = Integer.parseInt(sc.nextLine());
        
        // Busca una variable
        switch (dia) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Lunes");
                break;
            case 3:
                System.out.println("Martes");
                break;
            case 4:
                System.out.println("Miércoles");
                break;
            case 5:
                System.out.println("Jueves");
                break;
            case 6:
                System.out.println("Viernes");
                break;
            case 7:
                System.out.println("Sábado");
                break;
            default:
                System.out.println("Soy un método por defecto: ");
        }
        sc.close ();
        
    }
    
}
