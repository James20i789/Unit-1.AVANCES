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
public class progr005exercise10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int number;
        
        System.out.println("DATOS DE ENTRADA");
        System.out.println("Numero: ");
        number = Integer.parseInt(sc.nextLine());

        if (number > 0) {
             System.out.println("Datos de Salida");
            System.out.println("Resultado: Positivo");
        } else {
             System.out.println("Datos de Salida");
            System.out.println("Resultado: Negativo");

        }
        sc.close();
    }

}
