package br.com.lucas.carteira.calculos;

import br.com.lucas.carteira.modelos.Investimento;

public class ComparadorDeInvestimentos {
    private double totalAplicado;
    private double totalLucroLiquido;
    private String melhorNome;
    private double melhorLucro;

    public double getTotalAplicado() {
        return totalAplicado;
    }

    public double getTotalLucroLiquido() {
        return totalLucroLiquido;
    }

    public String getMelhorNome() {
        return melhorNome;
    }

    public double getMelhorLucro() {
        return melhorLucro;
    }

    public void inclui(Investimento investimento) {
        double lucro = investimento.calcularLucroLiquido();

        totalAplicado += investimento.getValorAplicado();
        totalLucroLiquido += lucro;

        if (lucro > melhorLucro) {
            melhorLucro = lucro;
            melhorNome = investimento.getNome();
        }
    }
}
