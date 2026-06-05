/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package SecuenciasTarea;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class variablesforms {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner leer = new Scanner(System.in);
        int entero; // 5, 6, 8, -10, 
        double decimal; // 4.6, 5.21, 6.1
        String cadena; //"James Ríos", "A", "456"
        char letra; // 'A', 'B', 'C'
        boolean valor = true;

        System.out.print("Valor Entero: ");
        System.out.println("int: ");
        entero = Integer.parseInt(leer.nextLine());

        System.out.print("Valor Decimal: ");
        System.out.println("double: ");
        decimal = Double.parseDouble(leer.nextLine());

        System.out.print("Cadena: ");
        System.out.println("String: ");
        cadena = leer.nextLine();

        System.out.print("Letra: ");
        System.out.println("char: ");
        letra = leer.nextLine().charAt(0);

        System.out.println("Valores: ");
        System.out.println("boolean: ");
        
        valor = true;

        System.out.println("VALORES INGRESADOS");
        System.out.println("Valor Entero: " + entero);
        System.out.println("Valor Decimal: " + decimal);
        System.out.println("Cadena: " + cadena);
        System.out.println("Letra: " + letra);
        System.out.println("Booleano: " + valor);
        leer.close();

    }

}
