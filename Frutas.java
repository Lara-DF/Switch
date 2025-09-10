/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.frutas;

/**
 *
 * @author FATEC ZONA LESTE
 */
import java.util.Scanner;
public class Frutas {
    
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite um número de 1 a 3: ");
            int numero = scanner.nextInt();
            switch (numero) {
                case 1 -> System.out.println("Abacate");
                case 2 -> System.out.println("Banana");
                case 3 -> System.out.println("Uva");
                default -> System.out.println("Fruta inválida");
            }
            // Não esquecer de fechar o Scanner
        }
    }
}

