package br.com.lucas.carteira.calculos;

import br.com.lucas.carteira.modelos.TemRisco;

public class AnalisadorDeRisco {

    private double riscototal;
    private int quantidadeAvaliacao;

    public void avalia(TemRisco item) {
        int risco = item.getNivelDeRisco();
        System.out.println("nome: " + item.getNome());
        System.out.println("risco: " + risco);

        if (risco <= 2) {
            System.out.println("o nivel do risco é conservador");
        } else if (risco <= 3) {
            System.out.println("o nivel do risco é moderado");
        } else {
            System.out.println("o nivel do risco é arrojado");
        }
        riscototal += risco;
        quantidadeAvaliacao++;
    }

    public double calcularRiscoMedio() {
        return riscototal /quantidadeAvaliacao;
    }

}
