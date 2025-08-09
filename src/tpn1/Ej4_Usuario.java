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
public class Ej4_Usuario {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int edad;
        String nombre;
        System.out.print("Ingrese su nombre: ");
        nombre = input.nextLine();
        System.out.print("Ingrese su edad: ");
        edad = Integer.parseInt(input.nextLine());
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
}
