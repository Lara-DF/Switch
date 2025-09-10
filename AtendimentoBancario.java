/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atendimentobancario;

/**
 *
 * @author FATEC ZONA LESTE
 */
import java.util.Scanner;
public class AtendimentoBancario {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 1000;

        try {
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Sacar dinheiro");
            System.out.println("3 - Depositar dinheiro");
            System.out.println("4 - Encerrar atendimento");

            System.out.print("Digite a opção: ");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> System.out.println("Saldo: R$ " + saldo);
                case 2 -> {
                    System.out.print("Digite o valor do saque: ");
                    double saque = sc.nextDouble();
                    if (saque > saldo) {
                        System.out.println("Saldo insuficiente");
                    } else {
                        saldo -= saque;
                        System.out.println("Novo saldo: R$ " + saldo);
                    }
                }
                case 3 -> {
                    System.out.print("Digite o valor do depósito: ");
                    double deposito = sc.nextDouble();
                    saldo += deposito;
                    System.out.println("Novo saldo: R$ " + saldo);
                }
                case 4 -> System.out.println("Atendimento encerrado");
                default -> System.out.println("Opção inválida");
            }

        } catch (Exception e) {
            System.out.println("Valor digitado inválido");
        } finally {
            sc.close();
            System.out.println("Programa encerrado");
        }
    }
}