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
public class progr00191 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        
        String action;
        action = sc.nextLine();
        
        switch (action) {
            case "List":
                System.out.println("Soy un List");
                break;
            case "Insert":
                System.out.println("Soy un Insert");
                break;
            case "Update":
                System.out.println("Soy un metódo de actualización");
                break;
            case "Delete":
                System.out.println("Soy un Delete");
                break;
            case "Search":
                System.out.println("Soy un search");
                break;
            default:
                throw new AssertionError();
        }
        sc.close();
    }
    
}
