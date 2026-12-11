package br.com.alura.screenmatch.modelos;

public class Produto {
    private String nome;
    private double preco;

    public double desconto(double descontoPercentual){
        if (descontoPercentual < 0 || descontoPercentual > 100) {
            System.out.println("Desconto inválido: " + descontoPercentual);
            return preco;
        } else {
            return preco - (preco * descontoPercentual / 100);
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            System.out.println("preço inválido: " + preco);
        } else {
            this.preco = preco;
        }
    }
}
