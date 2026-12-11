package br.com.lucas.carteira.modelos;

public class Cdb extends Investimento {
    private String banco;

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        if (banco == null || banco.isBlank()) {
            System.out.println("Banco não preenchido!");
            return;
        }
        this.banco = banco;
    }

    public double calcularAliquota() {
        if (getMeses() <= 6) {
            return 22.5;
        } else if (getMeses() <= 12) {
            return 20;
        } else if (getMeses() <= 24) {
            return 17.5;
        } else {
            return 15;
        }
    }

    @Override
    public double calcularImposto() {
        return calcularLucroBruto() * calcularAliquota() / 100;
    }

    @Override
    public void mostraFicha() {
        super.mostraFicha();
        System.out.println("Banco: " + banco);
        System.out.printf("Alíquota de IR: %.1f%%%n", calcularAliquota());
    }
}
