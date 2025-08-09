/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpn1;

import java.util.Scanner;

/**
 *
 * @author mts23
 */
public class Ej5_Calculadora {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1, num2;
        
        System.out.print("Ingrese el 1er número: ");
        num1 = Integer.parseInt(input.nextLine());
        System.out.print("Ingrese el 2do número: ");
        num2 = Integer.parseInt(input.nextLine());
        
        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Resta: " + (num1 - num2));
        System.out.println("Multiplicación: " + (num1 * num2));
        System.out.println("División: " + (num1 / num2));
    }
}
