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
public class progr00311 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        double x1, y1, x2, y2, e, f, g;
        System.out.println("Datos de entrada: ");
        System.out.print("a = ");
        x1 = Double.parseDouble(sc.nextLine());
        System.out.println(" b = ");
        y1 = Double.parseDouble(sc.nextLine());
        System.out.println(" c = ");
        x2 = Double.parseDouble(sc.nextLine());
        System.out.println(" d = ");
        y2 = Double.parseDouble(sc.nextLine());

        e = x1 - x2;
        f = y1 - y2;
        g = Math.sqrt(Math.pow(e, 2) + Math.pow(f, 2));
        System.out.println("Datos de salida");
        System.out.println("Resultado: " + g);
        sc.close();

    }

}
