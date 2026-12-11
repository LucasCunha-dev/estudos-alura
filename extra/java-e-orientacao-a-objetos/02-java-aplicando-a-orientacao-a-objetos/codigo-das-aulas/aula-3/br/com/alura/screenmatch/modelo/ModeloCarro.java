package br.com.alura.screenmatch.modelo;

public class ModeloCarro extends Carro{
    private String cor;
    private int velocidadeMaxima;
    private  int espacoParaPessoas;

    public void setCor(String cor) {
        this.cor = cor;
    }
    public String getCor() {
        return cor;
    }
    public void setVelocidadeMaxima(int velocidadeMaxima) {
        this.velocidadeMaxima = velocidadeMaxima;
    }
    public int getVelocidadeMaxima() {
        return velocidadeMaxima;
    }
    public int getEspacoParaPessoas() {
        return espacoParaPessoas;
    }
    public void setEspacoParaPessoas(int espacoParaPessoas) {
        this.espacoParaPessoas = espacoParaPessoas;
    }

    // Sobrescrita: aproveita a ficha de Carro (super.exibirFicha())
    // e acrescenta o que é próprio de ModeloCarro.
    @Override
    public void exibirFicha() {
        super.exibirFicha();
        System.out.println("cor: " + cor);
        System.out.println("velocidade máxima: " + velocidadeMaxima + " km/h");
        System.out.println("espaço para pessoas: " + espacoParaPessoas);
    }

}

