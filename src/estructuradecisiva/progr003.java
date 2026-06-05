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
public class progr003 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner teclado = new Scanner(System.in);
        int numero;
        
        System.out.println("Datos de entrada");
        System.out.println("Numero: ");
        numero = Integer.parseInt(teclado.nextLine());

        if (numero >= 0) {
            System.out.println("Datos de salida");
            System.out.println("Resultado: Positivo");
        } else {
            System.out.println("Datos de salida");
            System.out.println("Resultado: Negativo");
        }
        teclado.close();
    }

}
