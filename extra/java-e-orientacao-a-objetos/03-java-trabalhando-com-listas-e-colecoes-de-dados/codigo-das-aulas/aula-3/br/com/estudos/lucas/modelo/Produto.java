package br.com.estudos.lucas.modelo;

public class Produto {
    private String nome;
    private int quantidade;
    private double preco;
    private int tamanho;

    public Produto(String nome, int quantidade, double preco, int tamanho) {
        this.setNome(nome);
        this.setQuantidade(quantidade);
        this.setPreco(preco);
        this.setTamanho(tamanho);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new  IllegalArgumentException("nome invalido");
        }
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            throw new IllegalArgumentException("preço invalido");
        }
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
         if (quantidade <= 0) {
            throw new IllegalArgumentException("quantidade invalida");
        }
        this.quantidade = quantidade;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        if (tamanho < 1 || tamanho > 5) {
            throw new IllegalArgumentException("tamanho invalido: o tamanho vai de 1 a 5");
        }
        this.tamanho = tamanho;
    }

    @Override 
    public String toString() {
        return "nome do produto: " + nome + " quantidade: " + quantidade + " preço: R$" + preco + " tamanho: " + tamanho;
    }

   
}