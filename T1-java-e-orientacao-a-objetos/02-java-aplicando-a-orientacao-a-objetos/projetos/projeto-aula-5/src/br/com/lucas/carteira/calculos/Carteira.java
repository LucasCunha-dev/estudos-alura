package br.com.lucas.carteira.calculos;

import br.com.lucas.carteira.modelos.Investimento;

public class Carteira {
    private int quantidade;
    private double totalAplicado;
    private double totalLucroBruto;
    private double totalImposto;
    private double totalLucroLiquido;
    private String nomeDoMelhor;
    private double melhorLucro;

    public int getQuantidade() {
        return quantidade;
    }

    public double getTotalAplicado() {
        return totalAplicado;
    }

    public double getTotalLucroLiquido() {
        return totalLucroLiquido;
    }

    public String getNomeDoMelhor() {
        return nomeDoMelhor;
    }

    public void adiciona(Investimento investimento) {
        double lucro = investimento.calcularLucroLiquido();

        if (quantidade == 0 || lucro > melhorLucro) {
            melhorLucro = lucro;
            nomeDoMelhor = investimento.getNome();
        }

        quantidade++;
        totalAplicado += investimento.getValorAplicado();
        totalLucroBruto += investimento.calcularLucroBruto();
        totalImposto += investimento.calcularImposto();
        totalLucroLiquido += lucro;

        System.out.printf("%s entrou na carteira (lucro líquido: R$ %.2f)%n",
                investimento.getNome(), lucro);
    }

    public double calcularRentabilidade() {
        if (totalAplicado == 0) {
            return 0;
        }
        return totalLucroLiquido / totalAplicado * 100;
    }

    public void mostraResumo() {
        if (quantidade == 0) {
            System.out.println("Carteira vazia.");
            return;
        }

        System.out.printf("""
            ===== Resumo da carteira =====
            Investimentos: %d
            Total aplicado: R$ %.2f
            Lucro bruto: R$ %.2f
            Imposto: R$ %.2f
            Lucro líquido: R$ %.2f
            Rentabilidade líquida: %.2f%%
            Melhor investimento: %s
            """, quantidade, totalAplicado, totalLucroBruto, totalImposto,
                totalLucroLiquido, calcularRentabilidade(), nomeDoMelhor);
    }
}
