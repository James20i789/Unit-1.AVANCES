/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PRACTICECLASSD303;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class PRACTICE005LOGIN1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // LOGIN DE INICIÓN DE SESIÓN DE REGISTROS
        Scanner sc = new Scanner(System.in);

        
        System.out.println("INGRESA EL ID");
        String id = sc.nextLine();

        System.out.println("Ingresa la contraseña");
        String contraseña = sc.nextLine();

        if (id.equals("SISTEMAS") && contraseña.equals("UPEU.TPP")) {
            System.out.println("Datos de correo e inicio de sesión con éxito");

            // REGISTRO DE DATOS
            System.out.println("Ingresa tu nombre: ");
            String nombre = sc.nextLine();

            System.out.println("Ingresa tu apellido: ");
            String apellido = sc.nextLine();

            System.out.println("Ingresa tu correo: ");
            String correo = sc.nextLine();

            System.out.println("Ingresa tu dirección: ");
            String dirección = sc.nextLine();

            System.out.println("Ingresa el nombre del padre: ");
            String nombrePadre = sc.nextLine();

            System.out.println("Ingresa el nombre de la madre: ");
            String nombreMadre = sc.nextLine();

            System.out.println("\nDatos registrados: ");
            System.out.println("Nombre: " + nombre);
            System.out.println("Apellido: " + apellido);
            System.out.println("Correo:" + correo);
            System.out.println("Dirección: " + dirección);
            System.out.println("Nombre del padre: " + nombrePadre);
            System.out.println("Nombre de la madre: " + nombreMadre);

        } else {
            System.out.println("ID ó tu contraseña es correcto");
            System.out.println("ID ó tu contraseña es incorrecto");
        
        }
        sc.close();

    }

}
