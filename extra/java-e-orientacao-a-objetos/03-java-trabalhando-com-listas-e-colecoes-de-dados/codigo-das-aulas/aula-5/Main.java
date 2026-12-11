import java.util.Scanner;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        // PASSO 1: Scanner lê o que é digitado no teclado
        Scanner leitura = new Scanner(System.in);

        // PASSO 2: lê o limite e cria o cartão
        System.out.println("Digite o limite do cartão:");
        double limite = leitura.nextDouble();
        CartaoDeCredito cartao = new CartaoDeCredito(limite);

        // PASSO 3: controla o loop (0 = sair)
        int sair = 1;

        // PASSO 4: repete enquanto não digitar 0
        while (sair != 0) {
            System.out.println("Digite a descrição da compra:");
            String descricao = leitura.next();

            System.out.println("Digite o valor da compra:");
            double valor = leitura.nextDouble();

            Compra compra = new Compra(descricao, valor);
            boolean compraRealizada = cartao.lancaCompra(compra);

            if (compraRealizada) {
                System.out.println("Compra realizada!");
                System.out.println("Digite 0 para sair ou 1 para continuar");
                sair = leitura.nextInt();
            } else {
                System.out.println("Saldo insuficiente!");
                sair = 0;
            }
        }

        // PASSO 5
        System.out.println("***********************");
        System.out.println("COMPRAS REALIZADAS:\n");

        // PASSO 6: ordena usando o compareTo() da Compra
        Collections.sort(cartao.getCompras());

        // PASSO 7
        for (Compra c : cartao.getCompras()) {
            System.out.println(c.getDescricao() + " - " + c.getValor());
        }

        // PASSO 8
        System.out.println("\n***********************");
        System.out.println("Saldo do cartão: " + cartao.getSaldo());

        leitura.close();
    }
}
