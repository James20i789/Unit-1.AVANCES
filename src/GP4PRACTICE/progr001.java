/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package GP4PRACTICE;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class progr001 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int a, b, temp;
        System.out.println("Datos de entrada: ");
        System.out.print("a = ");
        a = Integer.parseInt(sc.nextLine());
        System.out.println(" b = ");
        b = Integer.parseInt(sc.nextLine());

        //process
        temp = a;
        a = b;
        b = temp;
        //salida
        System.out.println("DATOS DE SALIDA");
        System.out.println(" a = " + a);
        System.out.println("b = " + b);
        sc.close ();
    }

}
