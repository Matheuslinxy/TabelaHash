package Cadastro;

    public class Pessoa {
        public String cpf;
        public String nome;
        public int idade;

        public Pessoa(String cpf, String nome, int idade) {
            this.cpf = cpf;
            this.nome = nome;
            this.idade = idade;
        }

        @Override
        public String toString() {
            return cpf + " - " + nome + " - " + idade + " anos";
        }
    }


