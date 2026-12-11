public class Compra implements Comparable<Compra> {
    private String descricao;
    private double valor;

    public Compra(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }
    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Compra: descricao =" + descricao + " valor = " + valor;
    }

    // regra de ordenação: pelo valor (menor primeiro)
    // double é primitivo e não tem .compareTo(), então vira Double (wrapper)
    @Override
    public int compareTo(Compra outraCompra) {
        return Double.valueOf(this.valor).compareTo(Double.valueOf(outraCompra.valor));
    }
}
