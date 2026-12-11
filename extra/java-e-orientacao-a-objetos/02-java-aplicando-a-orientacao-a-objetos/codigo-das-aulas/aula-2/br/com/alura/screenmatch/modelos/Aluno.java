package br.com.alura.screenmatch.modelos;

public class Aluno {
    private String nome;
    private double somaDasNotas;
    private int totalDeNotas;

    public void adicionarNota(double nota) {
        if (nota < 0 || nota > 10) {
            System.out.println("Nota inválida: " + nota);
            return;
        }
        somaDasNotas += nota;
        totalDeNotas++;
    }

    public double calcularMedia() {
        if (totalDeNotas == 0) {
            return 0;
        }
        return somaDasNotas / totalDeNotas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getTotalDeNotas() {
        return totalDeNotas;
    }
}
