import br.com.lucas.carteira.modelos.Investimento;

public class Main {
    public static void main(String[] args) {
        Investimento investimento1 = new Investimento();

        // 1. Investimento com dados certos
        investimento1.setNome("CDB");
        investimento1.setValorAplicado(10000);
        investimento1.setTaxaMensal(3);
        investimento1.setMeses(10);
        investimento1.setTemImposto(true);
        investimento1.mostraFicha();
        System.out.printf("Lucro bruto: R$ %.2f%n", investimento1.calcularLucroBruto());
        System.out.printf("Lucro líquido: R$ %.2f%n", investimento1.calcularLucroLiquido());

        // 2. Tentando estragar, um valor de cada vez
        System.out.println("\nTentando colocar nome vazio...");
        investimento1.setNome("");
        System.out.println("Nome continua: " + investimento1.getNome());

        System.out.println("\nTentando colocar valor aplicado = -10000...");
        investimento1.setValorAplicado(-10000);
        System.out.printf("Valor aplicado continua: R$ %.2f%n", investimento1.getValorAplicado());

        System.out.println("\nTentando colocar taxa mensal = 10%...");
        investimento1.setTaxaMensal(10);
        System.out.printf("Taxa mensal continua: %.2f%%%n", investimento1.getTaxaMensal());

        System.out.println("\nTentando colocar 500 meses...");
        investimento1.setMeses(500);
        System.out.println("Meses continuam: " + investimento1.getMeses());

        System.out.println("\nDepois das tentativas, a ficha continua igual:");
        investimento1.mostraFicha();
        System.out.printf("Lucro bruto: R$ %.2f%n", investimento1.calcularLucroBruto());
        System.out.printf("Lucro líquido: R$ %.2f%n", investimento1.calcularLucroLiquido());

        // 3. Comparando um CDB (com imposto) e uma LCI (sem imposto)
        System.out.println("\n--- Comparando com uma LCI ---");

        Investimento investimento2 = new Investimento();
        investimento2.setNome("LCI");
        investimento2.setValorAplicado(10000);
        investimento2.setTaxaMensal(2);
        investimento2.setMeses(10);
        investimento2.setTemImposto(false);
        investimento2.mostraFicha();
        System.out.printf("Lucro bruto: R$ %.2f%n", investimento2.calcularLucroBruto());
        System.out.printf("Lucro líquido: R$ %.2f%n", investimento2.calcularLucroLiquido());

        double lucro1 = investimento1.calcularLucroLiquido();
        double lucro2 = investimento2.calcularLucroLiquido();

        System.out.println();
        if (lucro1 > lucro2) {
            System.out.println("Rendeu mais: " + investimento1.getNome());
        } else if (lucro2 > lucro1) {
            System.out.println("Rendeu mais: " + investimento2.getNome());
        } else {
            System.out.println("Os dois renderam o mesmo valor.");
        }
    }

}

