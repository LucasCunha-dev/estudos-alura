import java.util.Scanner;

public class Simulador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Bem-vindo ao painel de investimento!%n");
        System.out.printf("Aqui nós cuidamos dos seus investimentos. É só colocar as informações e você terá os seus dados.%n");
        System.out.printf("Qual é o seu saldo? %n");
        // Aceita tanto vírgula (100000,00) quanto ponto (100000.00)
        double saldo = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
        System.out.printf("""
                Qual ação você deseja comprar?
                PETR4:      R$ 41,79
                Itaú:       R$ 42,34
                Vale S.A.:  R$ 57,09
                """);
        String acao = scanner.nextLine().trim().toLowerCase();
        double valorAcao;
        String nomeAcao;

        switch (acao) {
            case "petr4" -> {
                nomeAcao = "PETR4";
                valorAcao = 41.79;
            }
            case "itaú", "itau" -> {
                nomeAcao = "Itaú";
                valorAcao = 42.34;
            }
            case "vale s.a.", "vale s.a", "vale" -> {
                nomeAcao = "Vale S.A.";
                valorAcao = 57.09;
            }
            default -> {
                System.out.println("Opção inválida, usando PETR4");
                nomeAcao = "PETR4";
                valorAcao = 41.79;
            }
        }
        System.out.printf("Você escolheu a ação %s%n", nomeAcao);

        System.out.printf("""
            Qual é o seu perfil de investimento?
            conservador: 10%% ao ano
            moderado: 12%% ao ano
            arrojado: 15%% ao ano
            Qual?%n""");
        String perfil = scanner.nextLine().trim().toLowerCase();
        double porcentagemAno;

         switch (perfil) {
            case "conservador" -> {
                System.out.printf("Você escolheu o perfil Conservador. %n");
                porcentagemAno = 0.1;
            }
            case "moderado" -> {
                System.out.printf("Você escolheu o perfil moderado. %n");
                porcentagemAno = 0.12;
            }
            case "arrojado" -> {
                System.out.printf("Você escolheu o perfil arrojado. %n");
                porcentagemAno = 0.15;
            }
            default -> {
                System.out.printf("Opção inválida, usando o perfil conservador. %n");
                porcentagemAno = 0.1;
            }
         }

        System.out.printf("Quantos meses você quer simular?%n");
        int meses = scanner.nextInt();
        int porAnoInteiro = (int) (porcentagemAno * 100);
        // As contas de compra são feitas em centavos (números inteiros) para evitar
        // erros do double, como 292.53 / 41.79 dar 6.999... em vez de 7
        long saldoCentavos = Math.round(saldo * 100);
        long precoCentavos = Math.round(valorAcao * 100);
        int acoesPodeComprar = (int) (saldoCentavos / precoCentavos);
        long investidoCentavos = acoesPodeComprar * precoCentavos;
        double investimentoTotal = investidoCentavos / 100.0;
        double saldoRestante = (saldoCentavos - investidoCentavos) / 100.0;

        if (acoesPodeComprar <= 0) {
            System.out.printf("Saldo insuficiente: R$ %.2f não compra nenhuma ação de %s (R$ %.2f).%n",
                    saldo, nomeAcao, valorAcao);
            scanner.close();
            return;
        }

        

        System.out.printf("""
            ==============================
                SIMULADOR DE INVESTIMENTO
            ==============================
            Saldo disponível: R$ %.2f
            Ação: %s
            Preço por ação: R$ %.2f
            Rendimento esperado ao ano: %d%%
            Quantos meses quer simular: %d

            Você comprou %d ações e investiu R$ %.2f
            Sobrou R$ %.2f no saldo.%n%n""", saldo, nomeAcao, valorAcao, porAnoInteiro, meses,
         acoesPodeComprar, investimentoTotal, saldoRestante);
        double taxaMensal = porcentagemAno / 12;   // 12% ao ano ≈ 1% ao mês
        double valorAtual = investimentoTotal;

        for (int mes =1; mes <= meses; mes ++) {
                valorAtual = valorAtual * (1 + taxaMensal);
                System.out.printf("Mês %d: R$ %.2f%n", mes, valorAtual);
        }

        double lucro = valorAtual - investimentoTotal;
        System.out.printf("%nLucro em %d meses: R$ %.2f%n", meses, lucro);




        scanner.close();
    }
}
