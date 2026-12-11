package br.com.alura.screenmatch.modelo;

public class Carro {
    private String nome;
    private String modelo;
    private double precoAno1;
    private double precoAno2;
    private double precoAno3;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public double getPrecoAno1() {
        return precoAno1;
    }
    public double getPrecoAno2() {
        return precoAno2;
    }
    public double getPrecoAno3() {
        return precoAno3;
    }
    public void setPrecoAnos(double precoAno1, double precoAno2, double precoAno3 ) {
        this.precoAno1 = precoAno1;
        this.precoAno2 = precoAno2;
        this.precoAno3 = precoAno3;
    }

    public void exibirFicha(){
        System.out.println("nome do modelo: " + modelo);
        System.out.println("preço ano 1: " + precoAno1);
        System.out.println("preço ano 2: " + precoAno2);
        System.out.println("preço ano 3: " + precoAno3);
        System.out.println("o menor preço: " + calcularMenorPreço());
        System.out.println("o maior preço: " + calcularMaiorPreço());
    }

    public double calcularMenorPreço(){
        double menorPreco = precoAno1;
        if (precoAno2 < menorPreco) {
            menorPreco = precoAno2;
        }
        if (precoAno3 < menorPreco) {
            menorPreco = precoAno3;
        }
        return menorPreco;
    }

    public double calcularMaiorPreço(){
        double maiorPreco = precoAno1;
        if (precoAno2 > maiorPreco) {
            maiorPreco = precoAno2;
        }
        if (precoAno3 > maiorPreco) {
            maiorPreco = precoAno3;
        }
        return  maiorPreco;
    }

}
