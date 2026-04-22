package br.com.dsouza;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExercicioColecoes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> masculino = new ArrayList<>();
        List<String> feminino = new ArrayList<>();

        System.out.println("Quantas pessoas deseja cadastrar?");
        int quantidade = scanner.nextInt();
        scanner.nextLine(); // limpar buffer

        for (int i = 1; i <= quantidade; i++) {
            System.out.println("Digite o nome da pessoa " + i + ":");
            String nome = scanner.nextLine();

            System.out.println("Digite o sexo (M/F):");
            String sexo = scanner.nextLine().toUpperCase();

            if (sexo.equals("M")) {
                masculino.add(nome);
            } else if (sexo.equals("F")) {
                feminino.add(nome);
            } else {
                System.out.println("Sexo inválido! Pessoa ignorada.");
            }
        }

        System.out.println("\n--- Grupo Masculino ---");
        for (String nome : masculino) {
            System.out.println(nome);
        }

        System.out.println("\n--- Grupo Feminino ---");
        for (String nome : feminino) {
            System.out.println(nome);
        }

        scanner.close();
    }
}