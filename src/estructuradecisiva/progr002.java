/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package estructuradecisiva;

import java.util.Scanner;

/**
 *
 * @author James Ríos
 */
public class progr002 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int numero;
        
        System.out.println("Datos de entrada ");
        System.out.println("Ingrese un numero: ");
        numero = Integer.parseInt(sc.nextLine());
        
        if (numero % 2 == 0) {
            System.out.println("DATOS DE SALIDA");
            System.out.println("Resultado: Par");
        } else {
            System.out.println("DATOS DE SALIDA");
            System.out.println("Resultado: Impar");
        }
        sc.close();
    }

}
