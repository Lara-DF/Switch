/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jogos;

/**
 *
 * @author FATEC ZONA LESTE
 */

import java.util.Scanner;
public class Jogos {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite um número de 1 a 5: ");
            int numero = scanner.nextInt();

            switch (numero) {
                case 1 -> System.out.println("Minecraft");
                case 2 -> System.out.println("Brawl Stars");
                case 3 -> System.out.println("Fortnite");
                case 4 -> System.out.println("Sudoku");
                case 5 -> System.out.println("The Sims");
                default -> System.out.println("Jogo não encontrado");
            }
        }
    }
}
