/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PRACTICECLASSD303;

import java.util.Scanner;

/**
 *
 * @author James Rios
 */
public class progr001 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese su edad");
        int edad = sc.nextInt();
        
        System.out.println("Ingrese su edad");
        int edad1 = sc.nextInt();

        System.out.println("edad");
        System.out.println("Mi edad es: " + edad + "años");
        if (edad == 21 || edad1 == 19) {
            System.out.println("HOLA MUNDO");
        } else {
            System.out.println("JAMES");
        }
    }

}
