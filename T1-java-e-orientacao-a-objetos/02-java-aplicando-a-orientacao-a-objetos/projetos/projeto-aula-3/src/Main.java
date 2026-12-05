import br.com.lucas.carteira.calculos.ComparadorDeInvestimentos;
import br.com.lucas.carteira.modelos.Cdb;
import br.com.lucas.carteira.modelos.LciLca;

public class Main {
    public static void main(String[] args) {
        // 1. Um CDB e uma LCI, os dois com R$ 10.000 por 6 meses
        Cdb cdb = new Cdb();
        cdb.setNome("CDB");
        cdb.setBanco("Banco Inter");
        cdb.setValorAplicado(10000);
        cdb.setTaxaMensal(1);
        cdb.setMeses(6);

        LciLca lci = new LciLca();
        lci.setNome("LCI");
        lci.setValorAplicado(10000);
        lci.setTaxaMensal(0.85);
        lci.setMeses(6);

        System.out.println("===== Prazo de 6 meses =====\n");
        cdb.mostraFicha();
        System.out.printf("Lucro bruto: R$ %.2f%n", cdb.calcularLucroBruto());
        System.out.printf("Imposto: R$ %.2f%n", cdb.calcularImposto());
        System.out.printf("Lucro líquido: R$ %.2f%n%n", cdb.calcularLucroLiquido());

        lci.mostraFicha();
        System.out.printf("Lucro bruto: R$ %.2f%n", lci.calcularLucroBruto());
        System.out.printf("Imposto: R$ %.2f%n", lci.calcularImposto());
        System.out.printf("Lucro líquido: R$ %.2f%n%n", lci.calcularLucroLiquido());

        ComparadorDeInvestimentos comparador = new ComparadorDeInvestimentos();
        comparador.inclui(cdb);
        comparador.inclui(lci);
        System.out.println("Rendeu mais: " + comparador.getMelhorNome());
        System.out.printf("Total aplicado: R$ %.2f%n", comparador.getTotalAplicado());
        System.out.printf("Lucro líquido total: R$ %.2f%n", comparador.getTotalLucroLiquido());

        // 2. Os mesmos investimentos, agora por 30 meses
        cdb.setMeses(30);
        lci.setMeses(30);

        System.out.println("\n===== Prazo de 30 meses =====\n");
        cdb.mostraFicha();
        System.out.printf("Lucro bruto: R$ %.2f%n", cdb.calcularLucroBruto());
        System.out.printf("Imposto: R$ %.2f%n", cdb.calcularImposto());
        System.out.printf("Lucro líquido: R$ %.2f%n%n", cdb.calcularLucroLiquido());

        lci.mostraFicha();
        System.out.printf("Lucro bruto: R$ %.2f%n", lci.calcularLucroBruto());
        System.out.printf("Imposto: R$ %.2f%n", lci.calcularImposto());
        System.out.printf("Lucro líquido: R$ %.2f%n%n", lci.calcularLucroLiquido());

        // Comparador novo, para não somar com os totais dos 6 meses
        ComparadorDeInvestimentos comparador30 = new ComparadorDeInvestimentos();
        comparador30.inclui(cdb);
        comparador30.inclui(lci);
        System.out.println("Rendeu mais: " + comparador30.getMelhorNome());
        System.out.printf("Total aplicado: R$ %.2f%n", comparador30.getTotalAplicado());
        System.out.printf("Lucro líquido total: R$ %.2f%n", comparador30.getTotalLucroLiquido());
    }
}
