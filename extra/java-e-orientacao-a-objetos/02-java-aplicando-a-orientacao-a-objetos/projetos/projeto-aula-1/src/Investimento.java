public class Investimento {
    String nome;
    double valorAplicado;
    double taxaMensal;
    int meses;
    boolean temImposto;

    void mostraFicha() {
        System.out.printf("""
            Investimento: %s
            Valor aplicado: R$ %.2f
            Taxa mensal: %.2f%%
            Meses de simulação: %d
            """, nome, valorAplicado, taxaMensal, meses);
    }

    double calcularValorFinal() {
        double valor = valorAplicado;
        double taxa = taxaMensal / 100;

        for (int mes = 1; mes <= meses; mes++) {
            valor += valor * taxa;
        }
        return valor;
    }

    double calcularLucro() {
        double lucroBruto = calcularValorFinal() - valorAplicado;
        return lucroBruto;
    }

    double calcularLucroLiquido() {
        double lucroLiquido = calcularLucro();

        if (temImposto) {
            return lucroLiquido - lucroLiquido * 0.15;
        }
        return lucroLiquido;
    }

}
