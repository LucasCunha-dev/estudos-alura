package br.com.alura.screenmatch.modelos;

public class ContaBancaria {
    private int numeroConta;
    private double saldo;
    private String titular;

    public void depositar(double quantia) {
        if (quantia <= 0) {
            System.out.println("Valor inválido: " + quantia);
        } else {
            saldo += quantia;
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido: " + valor);
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente. Saldo atual: " + saldo);
        } else {
            saldo -= valor;
        }
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
}
