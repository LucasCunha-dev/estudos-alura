import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        var produto1 = new Produto("caneta", 300, 3.50);
        var produto2 = new Produto("borracha", 400, 5.0);
        var produto3 = new Produto("caderno", 200, 30);
        var produto4 = new ProdutoPerecivel("banana", 20, 3.5, LocalDate.of(2026, 12, 7));
        var leite = new ProdutoPerecivel("leite", 50, 6.90, LocalDate.of(2026, 12, 20));
        
        ArrayList<Produto> listaProdutos = new ArrayList<>();

        listaProdutos.add(produto1);
        listaProdutos.add(produto2);
        listaProdutos.add(produto3);
        listaProdutos.add(produto4);
        listaProdutos.add(leite);

        System.out.println("O tamanho da lista é: " + listaProdutos.size());
        System.out.println("o 2 produto: " + listaProdutos.get(1));
        System.out.println("lista completa: ");
        for (Produto produto : listaProdutos) {
            System.out.println(produto);
        }

        System.out.println("produtos perecíveis: ");
        for (Produto produto : listaProdutos) {
            if (produto instanceof ProdutoPerecivel) {
                ProdutoPerecivel perecivel = (ProdutoPerecivel) produto;
                System.out.println(perecivel.getNome() + " vence em " + perecivel.getDataValidade());
            }
        }
    }
}