import br.com.estudos.lucas.modelo.Produto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();
        produtos.add(new Produto("caneta", 300, 2.5, 1));
        produtos.add(new Produto("caderno", 120, 18.9, 3));
        produtos.add(new Produto("mochila", 25, 149.9, 5));
        produtos.add(new Produto("borracha", 500, 1.5, 1));
        produtos.add(new Produto("estojo", 60, 24.0, 2));
        produtos.add(new Produto("calculadora", 40, 59.9, 2));

        Comparator<Produto> porNome = Comparator.comparing(Produto :: getNome);
        Comparator<Produto> porQuantidade = Comparator.comparingInt(Produto :: getQuantidade);
        Comparator<Produto> porPreco = Comparator.comparingDouble(Produto :: getPreco);
        Comparator<Produto> porTamanho = Comparator.comparingInt(Produto :: getTamanho);

        System.out.println("===== preço maximo =====");
        System.out.println(Collections.max(produtos, porPreco));

        System.out.println("===== preço minimo =====");
        System.out.println(Collections.min(produtos, porPreco));

        System.out.println("===== menor quantidade =====");
        System.out.println(Collections.min(produtos, porQuantidade));

        System.out.println(" em ordem alfabetica");
        
        produtos.sort(porNome);
        produtos.forEach(System.out::println);


        System.out.println("do menor ao maior");

        produtos.sort(porTamanho);
        produtos.forEach(System.out::println);




        
    }

}
