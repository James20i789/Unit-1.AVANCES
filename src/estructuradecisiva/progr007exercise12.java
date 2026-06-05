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
public class progr007exercise12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int importe;

        System.out.println("Importe: ");
        importe = Integer.parseInt(sc.nextLine());

        if (importe > 4000) {
            System.out.println("CATEGORIA D");
        } else {
            if (importe > 2000) {
                System.out.println("CATEGORIA C");
            } else {
                if (importe > 1000) {
                    System.out.println("CATEGORIA B");
                } else {
                    System.out.println("CATEGORIA A");
                }
            }
        }
        sc.close();

    }
}
