package br.com.lucas.carteira.modelos;

public class LciLca extends Investimento implements TemRisco {
    @Override
    public double calcularImposto() {
        return 0;
    }
    
    @Override 
    public int getNivelDeRisco() {
        if (getValorAplicado() <= 250000) {
            return 1;
        }
        return 3;

    }
}
