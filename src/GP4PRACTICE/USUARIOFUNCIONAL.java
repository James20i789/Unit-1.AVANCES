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
public class USUARIOFUNCIONAL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner leer = new Scanner(System.in);
        String user, password;
        int a, b;
        boolean dato = false;
        
        System.out.println("BIENVENIDO");
        while (!dato) {
            System.out.println("Ingrese su USUARIO");
            user = leer.nextLine();
            System.out.println("Ingrese su CONTRASENA");
            password = leer.nextLine();

            if (password.equals("161109") && user.equals("James")) {
                System.out.println("Correct Password");
                System.out.println("");
                dato = true;
            } else {
                System.out.println("Contrasena correcta. Intente nuevamente.\n");
            }
        }

        System.out.println("Elija un menu");
        System.out.println("1. DESAYUNO");
        System.out.println("2. ALMUERZO");
        System.out.println("3. CENA");
        a = Integer.parseInt(leer.nextLine());
        System.out.println("\n");

        if (a == 1) {
            System.out.println("Ha seleccionado DESAYUNO");
            System.out.println("Seleccione un desayuno");
            System.out.println("1. Jugo surtido con Sandwich");
            System.out.println("2. Avena con huevo cocinado");
            System.out.println("3. Avena y pan ");
            System.out.println("4. Jugo de papaya con Sandwich");
            b = Integer.parseInt(leer.nextLine());
            System.out.println("\n");
            System.out.println("MUCHAS GRACIAS JAMES");
            System.out.println("MENU : DESAYUNO");
            if (b == 1) {
                System.out.println("DESAYUNO : Jugo surtido con Sandwich");
            } else if (b == 2) {
                System.out.println("DESAYUNO : Avena con huevo cocinado");
            } else if (b == 3) {
                System.out.println("DESAYUNO : Avena y pan ");
            } else if (b == 4) {
                System.out.println("DESAYUNO : Jugo de papaya con Sandwich ");
            } else {
                System.out.println("ERROR: Opción de desayuno inválida.");
            }
        } else if (a == 2) {
            System.out.println("Ha seleccionado ALMUERZO");
            System.out.println("Seleccione un almuerzo");
            System.out.println("1. Tallarines rojos");
            System.out.println("2. Causa rellena");
            System.out.println("3. Lomo saltado ");
            System.out.println("4. Arroz con pollo");
            b = Integer.parseInt(leer.nextLine());
            System.out.println("MUCHAS GRACIAS JAMES");
            System.out.println("MENU : ALMUERZO");
            if (b == 1) {
                System.out.println("ALMUERZO : Tallarines rojos");
            } else if (b == 2) {
                System.out.println("ALMUERZO : Causa rellena");
            } else if (b == 3) {
                System.out.println("ALMUERZO : Lomo saltado ");
            } else if (b == 4) {
                System.out.println("ALMUERZO : Arroz con pollo ");
            } else {
                System.out.println("ERROR: Opción de almuerzo inválida.");
            }
        } else if (a == 3) {
            System.out.println("Ha seleccionado CENA");
            System.out.println("Seleccione una comida");
            System.out.println("1. Cafe");
            System.out.println("2. Sopa");
            System.out.println("3. Avena");
            b = Integer.parseInt(leer.nextLine());
            System.out.println("MUCHAS GRACIAS James");
            System.out.println("MENU : CENA");
            if (b == 1) {
                System.out.println("CENA : Ajinomen");
            } else if (b == 2) {
                System.out.println("CENA : Pollo a la brasa");
            } else if (b == 3) {
                System.out.println("CENA : Avena");
            } else {
                System.out.println("ERROR: Opción de cena inválida.");
            }
        } else {
            System.out.println("ERROR: Opción de menú inválida.");
        }
        leer.close();
    }
}

    
    

