package Cadastro;

import java.util.LinkedList;

    public class TabelaHash {
        private LinkedList<Pessoa>[] tabela;
        private int tamanho;

        public TabelaHash(int tamanho) {
            this.tamanho = tamanho;
            tabela = new LinkedList[tamanho];
            for (int i = 0; i < tamanho; i++) {
                tabela[i] = new LinkedList<>();
            }
        }


        private int hash(String cpf) {
            return Math.abs(cpf.hashCode()) % tamanho;
        }


        public void inserir(Pessoa p) {
            int idx = hash(p.cpf);
            tabela[idx].add(p);
        }


        public Pessoa buscar(String cpf) {
            int idx = hash(cpf);
            for (Pessoa p : tabela[idx]) {
                if (p.cpf.equals(cpf)) return p;
            }
            return null;
        }


        public void remover(String cpf) {
            int idx = hash(cpf);
            tabela[idx].removeIf(p -> p.cpf.equals(cpf));
        }


        public void imprimir() {
            for (int i = 0; i < tamanho; i++) {
                System.out.print(i + ": ");
                for (Pessoa p : tabela[i]) {
                    System.out.print(p + " | ");
                }
                System.out.println();
            }
        }
    }


