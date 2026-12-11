package br.com.lucas.carteira.modelos;

public class Investimento {
    private String nome;
    private double valorAplicado;
    private double taxaMensal;
    private int meses;
    private boolean temImposto;

    public String getNome() {
        return nome;
    }

    public double getValorAplicado() {
        return valorAplicado;
    }

    public double getTaxaMensal() {
        return taxaMensal;
    }

    public int getMeses() {
        return meses;
    }

    public boolean isTemImposto() {
        return temImposto;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
           System.out.println("Nome não preenchido!");
           return; 
        }
        this.nome = nome;
    }

    public void setValorAplicado(double valorAplicado) {
        if (valorAplicado <= 0) {
            System.out.println("Valor aplicado inválido: " + valorAplicado);
            return;
        }
        this.valorAplicado = valorAplicado;
    }

    public void setTaxaMensal(double taxaMensal) {
        if (taxaMensal < 0 || taxaMensal > 5) {
            System.out.println("Taxa mensal inválida: " + taxaMensal);
            return;
        }
        this.taxaMensal = taxaMensal;
    }

    public void setMeses (int meses){
        if (meses < 1 || meses > 360) {
            System.out.println("Número de meses inválido: " + meses);
            return;
        }
        this.meses = meses;
    }

    public void setTemImposto(boolean temImposto) {
        this.temImposto = temImposto;
    }

    public void mostraFicha() {
        System.out.printf("""
            Investimento: %s
            Valor aplicado: R$ %.2f
            Taxa mensal: %.2f%%
            Meses de simulação: %d
            """, nome, valorAplicado, taxaMensal, meses);
    }

    public double calcularValorFinal() {
        double valor = valorAplicado;
        double taxa = taxaMensal / 100;

        for (int mes = 1; mes <= meses; mes++) {
            valor += valor * taxa;
        }
        return valor;
    }

    public double calcularLucroBruto() {
        double lucroBruto = calcularValorFinal() - valorAplicado;
        return lucroBruto;
    }

    public double calcularLucroLiquido() {
        double lucroLiquido = calcularLucroBruto();

        if (temImposto) {
            return lucroLiquido - lucroLiquido * 0.15;
        }
        return lucroLiquido;
    }

}
