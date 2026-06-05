/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Secuencias;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class prog002 {

    public static void main(String[] args) {
        //declarando las variables
        Scanner sc = new Scanner(System.in);
        int a = 1, b = 3, c = 5;
        
        System.out.println("DATOS DE ENTRADA");
        a = ((a + b + c) * b) / c;
        b = ((a + b) * c) / b;
        c = ((a + b + c) * (a - c)) % 2;
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("DATOS DE SALIDA");
        System.out.println("c = " + c);
        sc.close();

    }
}
