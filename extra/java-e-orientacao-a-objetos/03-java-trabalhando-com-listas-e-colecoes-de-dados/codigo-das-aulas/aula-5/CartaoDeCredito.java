
import java.util.List;
import java.util.ArrayList;

public class CartaoDeCredito {
    private double limiteSaldo;
    private double saldo;
    private List<Compra> compras;

    public double getSaldo() {
        return saldo;
    }
    public double getLimiteSaldo() {
        return limiteSaldo;
    }

    public CartaoDeCredito(double limiteSaldo) {
        this.limiteSaldo = limiteSaldo;
        this.saldo = limiteSaldo;
        this.compras = new ArrayList<>();
    }

    public boolean lancaCompra(Compra compra) {
        if(saldo >= compra.getValor()) {
            saldo -= compra.getValor();
            compras.add(compra);
            return true;
        }
        return false;
    }

    public List<Compra> getCompras() {
        return compras;
    }

}
