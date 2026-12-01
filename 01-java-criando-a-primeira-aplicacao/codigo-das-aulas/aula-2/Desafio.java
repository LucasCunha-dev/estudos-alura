public class Desafio { 
   public static void main(String[] args) { 
      double nota1 = 8.0;
      double nota2 = 6.0;
        double media = (nota1 + nota2) / 2;
        System.out.printf("A média das notas é: %.2f%n", media);    
      int preco1 = 100;
      double desconto = 20.23;
      int descontoreal= (int) (desconto);
      System.out.printf("o preço é: %d e o desconto é: %d%%%n", preco1, descontoreal);
      char letra = 'A';
      char letra2 = 'B';
      String nome = "Lucas";
        System.out.printf( nome + letra + " vai para a direita enquanto que" + nome + letra2 + " vai para a esquerda %n");
      double precoproduto = 50.25;
      int quantidade = 30;
       double valortotal = precoproduto * quantidade;
      double dolar = 5.25;
       double valortotaldolar = valortotal / dolar;
       System.out.printf("O preço do produto é: %.2f, a quantidade é: %d e o valor total é: %.2f%n", precoproduto, quantidade, valortotal);
       System.out.printf("O valor total em dólares é: %.2f%n", valortotaldolar);
      double precooriginal = 100.0;
      double percentualDesconto = 15.0;
        double valorDesconto = precooriginal * (percentualDesconto / 100);
        double precoComDesconto = precooriginal - valorDesconto;
       System.out.printf("O preço original é: %.2f, o percentual de desconto é: %.2f%% e o preço com desconto é: %.2f%n", precooriginal, percentualDesconto, precoComDesconto);
   }
}