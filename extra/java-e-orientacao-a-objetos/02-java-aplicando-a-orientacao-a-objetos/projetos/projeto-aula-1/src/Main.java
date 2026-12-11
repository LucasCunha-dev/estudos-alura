import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        Investimento investimento1 = new Investimento();

        System.out.print("Nome do investimento: ");
        investimento1.nome = ler.nextLine();

        System.out.print("Valor aplicado: ");
        investimento1.valorAplicado = ler.nextDouble();

        System.out.print("Taxa mensal (%): ");
        investimento1.taxaMensal = ler.nextDouble();

        System.out.print("Meses de simulação: ");
        investimento1.meses = ler.nextInt();

        System.out.print("Tem imposto? (true/false): ");
        investimento1.temImposto = ler.nextBoolean();

        System.out.println();
        investimento1.mostraFicha();
        System.out.printf("Lucro bruto: R$ %.2f%n", investimento1.calcularLucro());
        System.out.printf("Lucro líquido: R$ %.2f%n", investimento1.calcularLucroLiquido());

        System.out.println();
        System.out.println("Agora vamos cadastrar um segundo investimento.");
        ler.nextLine(); // descarta o Enter que sobrou depois do nextBoolean

        Investimento investimento2 = new Investimento();

        System.out.print("Nome do investimento: ");
        investimento2.nome = ler.nextLine();

        System.out.print("Valor aplicado: ");
        investimento2.valorAplicado = ler.nextDouble();

        System.out.print("Taxa mensal (%): ");
        investimento2.taxaMensal = ler.nextDouble();

        System.out.print("Meses de simulação: ");
        investimento2.meses = ler.nextInt();

        System.out.print("Tem imposto? (true/false): ");
        investimento2.temImposto = ler.nextBoolean();

        System.out.println();
        investimento2.mostraFicha();
        System.out.printf("Lucro bruto: R$ %.2f%n", investimento2.calcularLucro());
        System.out.printf("Lucro líquido: R$ %.2f%n", investimento2.calcularLucroLiquido());

        double lucro1 = investimento1.calcularLucroLiquido();
        double lucro2 = investimento2.calcularLucroLiquido();

        System.out.println();
        if (lucro1 > lucro2) {
            System.out.println("Rendeu mais: " + investimento1.nome);
        } else if (lucro2 > lucro1) {
            System.out.println("Rendeu mais: " + investimento2.nome);
        } else {
            System.out.println("Os dois investimentos renderam o mesmo valor.");
        }

        ler.close();
    }

}
