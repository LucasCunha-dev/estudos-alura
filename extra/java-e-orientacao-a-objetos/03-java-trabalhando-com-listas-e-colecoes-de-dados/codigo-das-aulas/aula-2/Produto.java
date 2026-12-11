public class Produto {
    private String nome;
    private int quantidade;
    private double preco;

    public Produto (String nome, int quantidade, double preco) {
        this.setNome(nome);
        this.setQuantidade(quantidade);
        this.setPreco(preco);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou nada");
        }
        this.nome = nome;
    }

    public int getQuantidade() {
        return quantidade;
    }
 
    public void setQuantidade(int quantidade) {
        if (quantidade < 0 ) {
            throw new  IllegalArgumentException("quantidade não pode ser negativo");
        }
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            throw new IllegalArgumentException("o preço não pode ser zero ou negativo ");
        }
        this.preco = preco;
    }
    
    @Override 
    public String toString() {
        return nome + " - " + quantidade + " un. - R$ " + preco;
    }
}

