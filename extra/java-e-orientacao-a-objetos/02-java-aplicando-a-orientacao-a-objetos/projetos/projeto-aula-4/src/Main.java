import br.com.lucas.carteira.calculos.AnalisadorDeRisco;
import br.com.lucas.carteira.modelos.Acao;
import br.com.lucas.carteira.modelos.Cdb;
import br.com.lucas.carteira.modelos.LciLca;

public class Main {
    public static void main(String[] args) {
        Cdb cdb = new Cdb();
        cdb.setNome("CDB");
        cdb.setBanco("Banco Inter");
        cdb.setValorAplicado(10000);

        Cdb cdbGrande = new Cdb();
        cdbGrande.setNome("CDB grande");
        cdbGrande.setBanco("Banco Inter");
        cdbGrande.setValorAplicado(300000);

        LciLca lci = new LciLca();
        lci.setNome("LCI");
        lci.setValorAplicado(10000);

        Acao petr4 = new Acao();
        petr4.setNome("PETR4");
        petr4.setQuantidade(100);
        petr4.setPreco(38);

        AnalisadorDeRisco analisador = new AnalisadorDeRisco();
        analisador.avalia(cdb);
        analisador.avalia(cdbGrande);
        analisador.avalia(lci);
        analisador.avalia(petr4);

        System.out.printf("Risco médio: %.2f%n", analisador.calcularRiscoMedio());

        // 8. Erro de propósito: tentar avaliar um Investimento "puro".
        // Descomentando (e importando br.com.lucas.carteira.modelos.Investimento), não compila:
        // "incompatible types: Investimento cannot be converted to TemRisco"
        // O Cdb pode porque tem "implements TemRisco". O Investimento não assinou
        // esse contrato: ele até tem getNome(), mas não tem getNivelDeRisco(),
        // e o Java não aceita só porque parece. Tem que estar escrito o implements.
        //
        // Investimento generico = new Investimento();
        // generico.setNome("Investimento genérico");
        // analisador.avalia(generico);
    }
}
