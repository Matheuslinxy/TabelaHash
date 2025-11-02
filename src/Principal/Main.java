package Principal;

import Cadastro.Pessoa;
import Cadastro.TabelaHash;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TabelaHash th = new TabelaHash(10);
        int op;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Inserir pessoa");
            System.out.println("2 - Buscar por CPF");
            System.out.println("3 - Remover por CPF");
            System.out.println("4 - Imprimir tabela");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1 -> {
                    System.out.print("CPF: "); String cpf = sc.nextLine();
                    System.out.print("Nome: "); String nome = sc.nextLine();
                    System.out.print("Idade: "); int idade = sc.nextInt(); sc.nextLine();
                    th.inserir(new Pessoa(cpf, nome, idade));
                    System.out.println("Pessoa inserida.");
                }
                case 2 -> {
                    System.out.print("CPF para buscar: "); String cpf = sc.nextLine();
                    Pessoa p = th.buscar(cpf);
                    System.out.println(p != null ? "Encontrado: " + p : "CPF não encontrado.");
                }
                case 3 -> {
                    System.out.print("CPF para remover: "); String cpf = sc.nextLine();
                    th.remover(cpf);
                    System.out.println("Remoção executada (se existia).");
                }
                case 4 -> th.imprimir();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while(op != 0);

        sc.close();
    }
}
