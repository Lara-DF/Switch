/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.meiosdetransporte;

/**
 *
 * @author FATEC ZONA LESTE
 */
import java.util.Scanner;
public class MeiosDeTransporte {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        try {
            int opcao, quantidade;
            double total;

            System.out.println("1 - Ônibus urbano");
            System.out.println("2 - Metrô");
            System.out.println("3 - Trem intermunicipal");
            System.out.println("4 - Ônibus rodoviário");

            System.out.print("Digite a opção: ");
            opcao = sc.nextInt();

            System.out.print("Digite a quantidade: ");
            quantidade = sc.nextInt();

            switch (opcao) {
                case 1: total = quantidade * 4.40; break;
                case 2: total = quantidade * 5.00; break;
                case 3: total = quantidade * 6.50; break;
                case 4: total = quantidade * 12.00; break;
                default:
                    System.out.println("Opção inválida");
                    return;
                    
                    
            }
            
        } catch (Exception e) {
            System.out.println("Valor digitado inválido");
            String total = null;

            System.out.println("Valor total: R$ " + total);

        } finally {
            sc.close();
            System.out.println("Programa encerrado");
        }
    }
}