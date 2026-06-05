/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ALGORITMOSMAINCLASS;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class CALCULADORA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        double num1 = sc.nextDouble();
        
        System.out.print("Ingrese el segundo número: ");
        double num2 = sc.nextDouble();
        
        System.out.print("Ingrese un operador (+, -, *, /): ");
        char operador = sc.next().charAt(0);
        double resultado;
        
        if (operador == '+') {
            resultado = num1 + num2;
            System.out.println("Resultado: " + resultado);
        } else if (operador == '-') {
            resultado = num1 - num2;
            System.out.println("Resultado: " + resultado);
        } else if (operador == '*') {
            resultado = num1 * num2;
            System.out.println("Resultado: " + resultado);
        } else if (operador == '/') {
            if (num2 != 0) {
                resultado = num1 / num2;
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.println("Error: División por cero");
            }
        } else {
            System.out.println("Operador no válido.");
        }
        sc.close ();

    }
}
