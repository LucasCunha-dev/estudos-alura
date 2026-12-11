package br.com.lucas.carteira.modelos;

public class Acao implements TemRisco{
    private String ticker;
    private int quantidade;
    private double preco;

    

    public void setNome(String ticker) {
        if (ticker == null || ticker.isBlank() ) {
            throw new IllegalArgumentException("palavra não aceita: " + ticker);
        }
        this.ticker = ticker;
    }

    public double getPreco() {
        return preco;
    }

    public  void setPreco(double preco) {
        if (preco <= 0) {
            throw new IllegalArgumentException ("valor invalido: " + preco);
        }
        this.preco = preco;
        
    }

    public int getQuantidade() {
        return quantidade;
    }

    public  void setQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException ("Quantidade invalida: " + quantidade);
        }
        this.quantidade = quantidade;
    }

   

    public  double calcularValorTotal() {
        double valorTotal = getQuantidade() * getPreco();
        return  valorTotal;
    }
    
    @Override 
    public String getNome() {
        return ticker;
    }

    // Sem este método a classe não compila: dá o erro
    // "Acao is not abstract and does not override abstract method getNivelDeRisco() in TemRisco".
    // O motivo é o "implements TemRisco": quem implementa a interface assina o contrato
    // e é obrigado a escrever todos os métodos dela (getNome e getNivelDeRisco).
    @Override
    public int getNivelDeRisco() {
        return 5;
    }
}
