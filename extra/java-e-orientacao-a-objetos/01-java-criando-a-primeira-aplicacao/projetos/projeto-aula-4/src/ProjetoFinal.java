import java.util.Scanner;

public class ProjetoFinal {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        // Preços fixos do projeto 3, guardados em centavos (números inteiros)
        // para evitar os erros do double nas contas de dinheiro
        long precoPetr4 = 4179;   // R$ 41,79
        long precoItau = 4234;    // R$ 42,34
        long precoVale = 5709;    // R$ 57,09

        // Quantas ações de cada empresa o investidor tem
        int qtdPetr4 = 0;
        int qtdItau = 0;
        int qtdVale = 0;

        System.out.printf("Bem-vindo à sua carteira de investimentos!%n");
        System.out.printf("Qual é o seu nome? %n");
        String nome = ler.nextLine().trim();

        // O saldo aceita vírgula ou ponto (1000,50 ou 1000.50).
        // Repete a pergunta até o usuário digitar um valor válido.
        long saldoCentavos = -1;
        while (saldoCentavos < 0) {
            System.out.printf("Qual é o seu saldo inicial? %n");
            String texto = ler.nextLine().trim().replace(",", ".");
            if (texto.matches("\\d+(\\.\\d{1,2})?")) {
                saldoCentavos = Math.round(Double.parseDouble(texto) * 100);
            } else {
                System.out.println("Valor inválido! Digite só números, como 1000 ou 1000,50.");
            }
        }

        int opcao = -1;
        while (opcao != 0) {
            System.out.printf("""

                ╔════════════════════════════════════════════╗
                ║               MINHA CARTEIRA               ║
                ╠════════════════════════════════════════════╣
                ║                                            ║
                ║   [1]  Ver minha carteira                  ║
                ║   [2]  Depositar                           ║
                ║   [3]  Comprar ações                       ║
                ║   [4]  Vender ações                        ║
                ║   [5]  Simular rendimento                  ║
                ║   [0]  Sair                                ║
                ║                                            ║
                ╚════════════════════════════════════════════╝
                Digite a opção desejada: """);
            if (ler.hasNextInt()) {
                opcao = ler.nextInt();
            } else {
                opcao = -1;   // não pode ser 0, senão o programa sairia
            }
            ler.nextLine();

            switch (opcao) {
                case 1 -> {
                    long valorPetr4 = qtdPetr4 * precoPetr4;
                    long valorItau = qtdItau * precoItau;
                    long valorVale = qtdVale * precoVale;
                    long totalInvestido = valorPetr4 + valorItau + valorVale;

                    System.out.printf("""

                        ╔════════════════════════════════════════════╗
                        ║  CARTEIRA DE %-29s ║
                        ╠════════════════════════════════════════════╣
                        ║  Saldo ........... R$ %,20.2f ║
                        ║  PETR4 ... %6d ações  R$ %,14.2f ║
                        ║  Itaú .... %6d ações  R$ %,14.2f ║
                        ║  Vale .... %6d ações  R$ %,14.2f ║
                        ╠════════════════════════════════════════════╣
                        ║  Total investido . R$ %,20.2f ║
                        ╚════════════════════════════════════════════╝
                        """, nome.toUpperCase(), saldoCentavos / 100.0,
                            qtdPetr4, valorPetr4 / 100.0,
                            qtdItau, valorItau / 100.0,
                            qtdVale, valorVale / 100.0,
                            totalInvestido / 100.0);
                }
                case 2 -> {
                    System.out.println("\nQuanto você quer depositar?");
                    String texto = ler.nextLine().trim().replace(",", ".");
                    if (!texto.matches("\\d+(\\.\\d{1,2})?")) {
                        System.out.println("Valor inválido! Digite só números, como 100 ou 100,50.");
                    } else {
                        long depositoCentavos = Math.round(Double.parseDouble(texto) * 100);
                        if (depositoCentavos <= 0) {
                            System.out.println("O depósito precisa ser maior que zero.");
                        } else {
                            saldoCentavos = saldoCentavos + depositoCentavos;
                            System.out.printf("Depósito feito! Novo saldo: R$ %,.2f%n", saldoCentavos / 100.0);
                        }
                    }
                }
                // Comprar e vender começam igual: escolher a ação e a quantidade.
                // Depois, o if lá embaixo decide se é compra (3) ou venda (4).
                case 3, 4 -> {
                    String operacao = (opcao == 3) ? "comprar" : "vender";
                    System.out.printf("""

                        Qual ação você quer %s?
                        [1] PETR4  R$ %,.2f  (você tem %d)
                        [2] Itaú   R$ %,.2f  (você tem %d)
                        [3] Vale   R$ %,.2f  (você tem %d)
                        """, operacao, precoPetr4 / 100.0, qtdPetr4,
                            precoItau / 100.0, qtdItau, precoVale / 100.0, qtdVale);
                    String escolha = ler.nextLine().trim().toLowerCase();

                    String nomeAcao;
                    long precoCentavos;
                    int qtdQueTenho;
                    switch (escolha) {
                        case "1", "petr4" -> {
                            nomeAcao = "PETR4";
                            precoCentavos = precoPetr4;
                            qtdQueTenho = qtdPetr4;
                        }
                        case "2", "itaú", "itau" -> {
                            nomeAcao = "Itaú";
                            precoCentavos = precoItau;
                            qtdQueTenho = qtdItau;
                        }
                        case "3", "vale" -> {
                            nomeAcao = "Vale";
                            precoCentavos = precoVale;
                            qtdQueTenho = qtdVale;
                        }
                        default -> {
                            nomeAcao = "";
                            precoCentavos = 0;
                            qtdQueTenho = 0;
                        }
                    }
                    if (nomeAcao.isEmpty()) {
                        System.out.println("Ação inválida! Voltando ao menu.");
                        continue;
                    }

                    System.out.printf("Quantas ações de %s você quer %s?%n", nomeAcao, operacao);
                    int quantidade = 0;
                    if (ler.hasNextInt()) {
                        quantidade = ler.nextInt();
                    }
                    ler.nextLine();
                    if (quantidade <= 0) {
                        System.out.println("A quantidade precisa ser um número inteiro maior que zero.");
                        continue;
                    }

                    long valorCentavos = quantidade * precoCentavos;

                    if (opcao == 3) {
                        if (valorCentavos > saldoCentavos) {
                            long maximo = saldoCentavos / precoCentavos;
                            System.out.printf("Saldo insuficiente! %d ações de %s custam R$ %,.2f e você tem R$ %,.2f.%n",
                                    quantidade, nomeAcao, valorCentavos / 100.0, saldoCentavos / 100.0);
                            System.out.printf("Com o seu saldo, dá para comprar até %d ações de %s.%n", maximo, nomeAcao);
                            continue;
                        }
                        saldoCentavos = saldoCentavos - valorCentavos;
                        switch (nomeAcao) {
                            case "PETR4" -> qtdPetr4 = qtdPetr4 + quantidade;
                            case "Itaú" -> qtdItau = qtdItau + quantidade;
                            case "Vale" -> qtdVale = qtdVale + quantidade;
                        }
                        System.out.printf("Compra feita! %d ações de %s por R$ %,.2f. Novo saldo: R$ %,.2f%n",
                                quantidade, nomeAcao, valorCentavos / 100.0, saldoCentavos / 100.0);
                    } else {
                        if (quantidade > qtdQueTenho) {
                            System.out.printf("Você só tem %d ações de %s. Não dá para vender %d.%n",
                                    qtdQueTenho, nomeAcao, quantidade);
                            continue;
                        }
                        saldoCentavos = saldoCentavos + valorCentavos;
                        switch (nomeAcao) {
                            case "PETR4" -> qtdPetr4 = qtdPetr4 - quantidade;
                            case "Itaú" -> qtdItau = qtdItau - quantidade;
                            case "Vale" -> qtdVale = qtdVale - quantidade;
                        }
                        System.out.printf("Venda feita! %d ações de %s por R$ %,.2f. Novo saldo: R$ %,.2f%n",
                                quantidade, nomeAcao, valorCentavos / 100.0, saldoCentavos / 100.0);
                    }
                }
                case 5 -> {
                    long totalInvestido = qtdPetr4 * precoPetr4 + qtdItau * precoItau + qtdVale * precoVale;
                    if (totalInvestido == 0) {
                        System.out.println("\nVocê ainda não tem ações. Compre alguma antes de simular.");
                        continue;
                    }

                    System.out.printf("""

                        Qual é o seu perfil de investimento?
                        conservador: 10%% ao ano
                        moderado: 12%% ao ano
                        arrojado: 15%% ao ano
                        """);
                    String perfil = ler.nextLine().trim().toLowerCase();
                    double porcentagemAno;
                    switch (perfil) {
                        case "conservador" -> porcentagemAno = 0.10;
                        case "moderado" -> porcentagemAno = 0.12;
                        case "arrojado" -> porcentagemAno = 0.15;
                        default -> {
                            System.out.println("Opção inválida, usando o perfil conservador.");
                            porcentagemAno = 0.10;
                        }
                    }

                    System.out.println("Quantos meses você quer simular?");
                    int meses = 0;
                    if (ler.hasNextInt()) {
                        meses = ler.nextInt();
                    }
                    ler.nextLine();
                    if (meses <= 0) {
                        System.out.println("O número de meses precisa ser maior que zero.");
                        continue;
                    }

                    // Mesmo laço do projeto 3, agora em cima do total investido da carteira
                    double investido = totalInvestido / 100.0;
                    double taxaMensal = porcentagemAno / 12;   // 12% ao ano ≈ 1% ao mês
                    double valorAtual = investido;
                    System.out.printf("%nTotal investido hoje: R$ %,.2f%n", investido);
                    for (int mes = 1; mes <= meses; mes++) {
                        valorAtual = valorAtual * (1 + taxaMensal);
                        System.out.printf("Mês %d: R$ %,.2f%n", mes, valorAtual);
                    }
                    System.out.printf("%nLucro em %d meses: R$ %,.2f%n", meses, valorAtual - investido);
                }
                case 0 -> System.out.println("\nSaindo... Até logo, " + nome + "!");
                default -> System.out.println("\nOpção inválida! Escolha de 0 a 5.");
            }
        }

        ler.close();
    }
}
