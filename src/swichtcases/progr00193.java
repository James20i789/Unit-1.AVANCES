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
public class progr00193 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        
        String notas;
        
        System.out.println("Datos de Entrada");
        notas = sc.nextLine();
        
        switch (notas) {
            case "Deficiente":
                System.out.println("La nota es deficiente");
             case "Regular":
                System.out.println("La nota es regular");
             case "Bueno":
                System.out.println("La nota es bueno");
             case "excelente":
                System.out.println("La nota es excelente");
                break;
            default:
                System.out.println("error");
        }
        sc.close();
    }
    
}
