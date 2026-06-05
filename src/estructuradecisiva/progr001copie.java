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
public class progr001copie {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner teclado = new Scanner(System.in);
        double prod1, prod2, prod3, string, descuento, total;
        String selva;
        
        System.out.println("Datos de entrada: ");
        System.out.println("Producto 01: ");
        prod1 = Double.parseDouble(teclado.nextLine());
        System.out.println("Producto 02: ");
        prod2 = Double.parseDouble(teclado.nextLine());
        System.out.println("Producto 03: ");
        prod3 = Double.parseDouble(teclado.nextLine());
        System.out.println("Región: ");
        selva = teclado.nextLine();

        total = prod1 + prod2 + prod3;
        if (total >= 1000 && selva.equals("selva")) {
            descuento = (total * 10) / 100;
            total = total - descuento;
        }
        System.out.println("Datos de Salida");
        System.out.println("total: " + total);
        teclado.close();

    }

}
