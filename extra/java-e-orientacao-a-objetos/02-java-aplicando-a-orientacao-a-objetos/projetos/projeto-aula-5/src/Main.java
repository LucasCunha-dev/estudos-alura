import br.com.lucas.carteira.calculos.AnalisadorDeRisco;
import br.com.lucas.carteira.calculos.Carteira;
import br.com.lucas.carteira.modelos.Acao;
import br.com.lucas.carteira.modelos.Cdb;
import br.com.lucas.carteira.modelos.LciLca;
import br.com.lucas.carteira.modelos.Poupanca;

public class Main {
    public static void main(String[] args) {
        Cdb cdb = new Cdb();
        cdb.setNome("CDB");
        cdb.setBanco("Banco Inter");
        cdb.setValorAplicado(10000);
        cdb.setTaxaMensal(1);
        cdb.setMeses(12);

        LciLca lci = new LciLca();
        lci.setNome("LCI");
        lci.setValorAplicado(10000);
        lci.setTaxaMensal(0.85);
        lci.setMeses(12);

        Poupanca poupanca = new Poupanca();
        poupanca.setNome("Poupança");
        poupanca.setValorAplicado(10000);
        poupanca.setTaxaMensal(0.5);
        poupanca.setMeses(12);

        cdb.mostraFicha();
        System.out.println();
        lci.mostraFicha();
        System.out.println();
        poupanca.mostraFicha();
        System.out.println();

        Carteira carteira = new Carteira();
        carteira.adiciona(cdb);
        carteira.adiciona(lci);
        carteira.adiciona(poupanca);
        System.out.println();
        carteira.mostraResumo();
        System.out.println();

        Acao petr4 = new Acao();
        petr4.setNome("PETR4");
        petr4.setQuantidade(100);
        petr4.setPreco(38);

        AnalisadorDeRisco analisador = new AnalisadorDeRisco();
        analisador.avalia(cdb);
        analisador.avalia(lci);
        analisador.avalia(poupanca);
        analisador.avalia(petr4);

        System.out.printf("Risco médio: %.2f%n", analisador.calcularRiscoMedio());

        // ===== Passo 6: testes de borda =====
        //
        // Teste 1: carteira vazia. Sai "Carteira vazia." e 0.0.
        // Sem o if do totalAplicado == 0 no calcularRentabilidade(), sai NaN:
        // com double, 0 / 0 não dá erro, o Java devolve NaN e segue sem avisar.
        //
        // Carteira vazia = new Carteira();
        // vazia.mostraResumo();
        // System.out.println(vazia.calcularRentabilidade());
        //
        // Teste 2: dinheiro parado (taxa 0, lucro 0). Sai "Melhor investimento: Dinheiro parado".
        // Sem o "quantidade == 0 ||" no if do adiciona, sai "Melhor investimento: null":
        // lucro 0 não é maior que melhorLucro 0, então ele nunca vira o melhor.
        // Era o defeito escondido do ComparadorDeInvestimentos.
        //
        // Poupanca parado = new Poupanca();
        // parado.setNome("Dinheiro parado");
        // parado.setValorAplicado(5000);
        // parado.setTaxaMensal(0);
        // parado.setMeses(12);
        // Carteira carteiraParada = new Carteira();
        // carteiraParada.adiciona(parado);
        // carteiraParada.mostraResumo();

        // ===== Passo 7: erros de propósito =====
        //
        // Erro 1: "incompatible types: Acao cannot be converted to Investimento"
        // A Acao tem risco (implements TemRisco), mas não é um Investimento.
        // O analisador pede TemRisco e aceita; a carteira pede Investimento e recusa.
        //
        // carteira.adiciona(petr4);
        //
        // Erro 2: "cannot find symbol: method getBanco()"
        // (precisa importar br.com.lucas.carteira.modelos.Investimento)
        // A variável é do tipo Investimento, e o Investimento não tem getBanco().
        // Quem decide o que pode ser chamado é o tipo da variável.
        // Mas inv.mostraFicha() compila e mostra banco e alíquota: quem decide
        // qual versão roda é o objeto de verdade, que é um Cdb.
        //
        // Investimento inv = cdb;
        // System.out.println(inv.getBanco());
        // inv.mostraFicha();
        //
        // Erro 3: "totalAplicado has private access in Carteira"
        // O private protege os totais: eles só mudam pelo adiciona.
        //
        // carteira.totalAplicado = 1000000;
    }
}
