package com.mycompany.main; 

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
      
        Scanner entrada = new Scanner(System.in);
        
    
        System.out.println("--- INICIANDO SISTEMA DE REGISTRO ---");
        
  
        System.out.print("Por favor, ingresa tu nombre completo: ");
        String nombre = entrada.nextLine();
  
        System.out.print("Ingresa tu fecha de nacimiento (ej. 15/05/2000): ");
        String fechaNacimiento = entrada.nextLine();
        
 
        System.out.print("Ingresa el nombre de tu centro de estudio: ");
        String centroEstudio = entrada.nextLine();
        
  W
        System.out.println("\n----------------------------------------");
        System.out.println("      DATOS REGISTRADOS CON ÉXITO       ");
        System.out.println("----------------------------------------");
        System.out.println("Nombre:            " + nombre);
        System.out.println("Fecha Nacimiento:  " + fechaNacimiento);
        System.out.println("Centro de Estudio: " + centroEstudio);
        System.out.println("----------------------------------------");
        
        entrada.close(); 
    }
}