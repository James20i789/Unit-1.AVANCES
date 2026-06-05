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
public class progr002copie2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        String day;
        
        System.out.println("Datos de entrada");
        System.out.println("Ingrese un day: ");
        day = sc.nextLine();
        
        if (day.equals("DIA 1")) {
            System.out.println("Datos de Salida");
            System.out.println("DOMINGO");
        } else {
            if (day.equals("DIA 2")) {
                 System.out.println("Datos de Salida");
                System.out.println("LUNES");
            } else {
                if (day.equals("DIA 3")) {
                     System.out.println("Datos de Salida");
                    System.out.println("MARTES");
                } else {
                    if (day.equals("DIA 4")) {
                         System.out.println("Datos de Salida");
                        System.out.println("MIERCOLES");
                    } else {
                        if (day.equals("DIA 5")) {
                             System.out.println("Datos de Salida");
                            System.out.println("JUEVES");
                        } else {
                            if (day.equals("DIA 6")) {
                                 System.out.println("Datos de Salida");
                                System.out.println("VIERNES");
                            } else {
                                System.out.println("Datos de Salida");
                                System.out.println("SABADO");
                                sc.close();
                            }
                        }
                    }
                }
            }
        }
    }
}
