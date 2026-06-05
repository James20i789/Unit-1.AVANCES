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
public class progr00192 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        int edad;
        String etapa = "";
        System.out.println("Ingrese el número de la edad");
        edad = Integer.parseInt(sc.nextLine());

        switch ((edad < 13) ? 0 : (edad < 18) ? 1 : (edad < 31) ? 2 : (edad < 61) ? 3 : (edad<120) ?4 : 5) {
            case 0:
                etapa = "niño";
                System.out.println("Se encuentra en categoria niño");
                break;
            case 1:
                etapa = "Adolescente";
                System.out.println("Se encuentra en categoria adolescente");
                break;
            case 2:
                etapa = "Joven";
                System.out.println("Se encuentra en categoria Joven");
                break;
            case 3:
                etapa = "Adulto";
                System.out.println("Se encuentra en categoria Adulto");
                break;
            case 4:
                etapa = "Adulto mayor";
                System.out.println("Se encuentra en categoria Adulto mayor");
                break;
             case 5:
                etapa = "Muerto";
                System.out.println("Se encuentra en categoria Muerto");
                break;
            default:
                System.out.println("Entra al caso por defecto");
        }
        System.out.println("La persona tiene una edad de: " + edad + "y se enecuentra en la etapa: " + etapa);
        sc.close();

    }

}
