/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio3;

/**
 *
 * @author Justin Leonardo Feijoo Paladines 
 */
import java.util.Scanner;
public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int edad;
        System.out.println("Ingrese la edad de una persona:");
        edad=sc.nextInt();
        if (edad>=18){
            System.out.println("Es mayor de edad");
        }
    }
}