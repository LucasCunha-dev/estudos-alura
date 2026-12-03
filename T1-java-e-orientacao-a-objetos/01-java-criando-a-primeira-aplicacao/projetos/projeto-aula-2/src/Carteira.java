public class Carteira {
   public static void main(String[] args) {
      double saldo = 10000.0;
      String acao = "BBAS3";
      double precoAcao = 30.0;
      int acoesPoderComprar = (int) (saldo / precoAcao);
      double investimentoTotal = acoesPoderComprar * precoAcao;
      double saldoRestante = saldo - (acoesPoderComprar * precoAcao);
      int rendimentoAno = 12;
      double rendimento1Ano = investimentoTotal * (rendimentoAno / 100.0);
      double saldoFinal = investimentoTotal + rendimento1Ano;
      System.out.println("""
        ==============================
                COMPRA DE AÇÕES
        ==============================
        Saldo inicial: R$ %.2f
        Ação: %s
        Preço por ação: R$ %.2f
        Ações que dá para comprar: %d
        Valor investido: R$ %.2f
        Sobra no saldo: R$ %.2f
        Rendimento esperado: %d,0%% ao ano
        Lucro esperado em 1 ano: R$ %.2f
        Valor estimado em 1 ano: R$ %.2f""".formatted(saldo, acao, precoAcao, acoesPoderComprar,
             investimentoTotal, saldoRestante, rendimentoAno, rendimento1Ano, saldoFinal));
   }
}