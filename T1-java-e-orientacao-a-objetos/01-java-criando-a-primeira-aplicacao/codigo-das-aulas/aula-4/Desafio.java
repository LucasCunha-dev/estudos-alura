import java.util.Scanner; 

public class Desafio {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.printf("qual é seu nome? %n");
        String nome = ler.nextLine();

        System.out.printf("Qual é seu saldo ? %n");
        double saldo = ler.nextDouble();
        ler.nextLine();

        System.out.printf("""
            Qual é seu tipo bancario ?

            Conta corrente: voltada para movimentação diária, pagamentos, transferências...
            Conta poupança: Focada em guardar dinheiro e gerar rendimentos mensais, com liquidez e regras próprias de movimentação.
            Conta de pagamentos: Usada para pagar boletos, fazer Pix, transferências e compras com cartão (pré ou pós-pago)...
            Conta salário: Aberta pelo empregador para receber salário ou remuneração, sem cobrança de tarifas...
            %n""");
        
        String perguntaTipo = ler.nextLine().trim().toLowerCase();
        String tipoBancario;

        
        switch (perguntaTipo) {
            case "conta corrente", "corrente" -> {
                System.out.println("Você escolheu a conta corrente! ");
                tipoBancario = "Conta corrente";
            }
            case "conta poupança", "poupança" -> {
                System.out.println("Você escolheu a conta poupança! ");
                tipoBancario = "Conta poupança";
            }
            case "conta de pagamentos", "de pagamentos","pagamentos" -> {
                System.out.println("Você escolheu a conta de pagamentos! ");
                tipoBancario = "Conta de pagamentos";
            }
             case "conta salário", "salário", "salario" -> {
                System.out.println("Você escolheu a conta salário! ");
                tipoBancario = "Conta salário";
            }
            default -> { System.out.println("Opção inválida escolha automatica: Conta corrente! ");
                tipoBancario = "Conta corrente";
            }
        }

        int opcao = 0;
        while (opcao != 4) {
            System.out.printf("""

                ╔════════════════════════════════════════════╗
                ║              DADOS DO CLIENTE              ║
                ╠════════════════════════════════════════════╣
                ║                                            ║
                ║  Nome ............ %-23s ║
                ║  Tipo de conta ... %-23s ║
                ║  Saldo ........... R$ %-,20.2f ║
                ║                                            ║
                ╚════════════════════════════════════════════╝
                """, nome, tipoBancario, saldo);

            System.out.printf("""
                ╔════════════════════════════════════════════╗
                ║                 OPERAÇÕES                  ║
                ╠════════════════════════════════════════════╣
                ║                                            ║
                ║   [1]  Consultar saldo                     ║
                ║   [2]  Receber valor                       ║
                ║   [3]  Transferir valor                    ║
                ║   [4]  Sair                                ║
                ║                                            ║
                ╚════════════════════════════════════════════╝
                Digite a opção desejada: """);
            if (ler.hasNextInt()) {
                opcao = ler.nextInt();
            } else {
                opcao = 0;
            }
            ler.nextLine();
            switch (opcao) {
                case 1 -> {
                    System.out.println("\nVocê escolheu a opção consultar saldo.");
                    System.out.printf("Seu saldo é: R$ %,.2f%n", saldo);
                }
                case 2 -> {
                    System.out.println("\nVocê escolheu a opção receber valor.");
                    System.out.println("Quanto valor vai receber?");
                    double valor = ler.nextDouble();
                    saldo = saldo + valor;
                    System.out.printf("Valor recebido! Novo saldo: R$ %,.2f%n", saldo);
                }
                case 3 -> {
                    System.out.println("\nVocê escolheu a opção transferir valor.");
                    System.out.println("Quanto deseja transferir?");
                    double valor = ler.nextDouble();
                    if (valor > saldo) {
                        System.out.println("ERRO: saldo insuficiente! Você não pode transferir mais do que tem.");
                    } else {
                        saldo = saldo - valor;
                        System.out.printf("Transferência feita! Novo saldo: R$ %,.2f%n", saldo);
                    }
                }
                case 4 -> System.out.println("\nSaindo... Até logo, " + nome + "!");
                default -> {
                    System.out.println("\nOpção inválida! Escolha de 1 a 4.");
                    System.out.println("Pressione Enter para continuar...");
                    ler.nextLine();
                }
            }
            
        }

        ler.close();
    }
}