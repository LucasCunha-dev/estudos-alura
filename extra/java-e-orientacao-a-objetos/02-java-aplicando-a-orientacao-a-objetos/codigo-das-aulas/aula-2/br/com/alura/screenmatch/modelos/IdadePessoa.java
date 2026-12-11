package br.com.alura.screenmatch.modelos;

public class IdadePessoa {
    private String nome;
    private int idade;

    public void verificarIdade() {
        if (idade >= 18) {
            System.out.println(nome + " é maior de idade.");
        } else {
            System.out.println(nome + " é menor de idade.");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade < 0){
        System.out.println("Idade inválida: " + idade);
        return;
        }
        this.idade = idade;
    }

}
