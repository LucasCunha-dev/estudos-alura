import java.util.Scanner;
import java.util.Random;

public class Adivinhacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numeroSecreto = new Random().nextInt(100);
        int tentativas;

        System.out.println("Bem-vindo ao jogo de adivinhação!");
        System.out.println("Tente adivinhar o número secreto entre 0 e 99.");
        System.out.println("Qual dificuldade você deseja? Digite facil, medio ou dificil (sem acento):");
        String dificuldade = scanner.nextLine().trim().toLowerCase();

        switch (dificuldade) {
            case "facil" -> tentativas = 15;
            case "medio" -> tentativas = 10;
            case "dificil" -> tentativas = 5;
            default -> {
                System.out.println("Opção inválida, usando o nível médio.");
                tentativas = 10;
            }
        }

        System.out.printf("Você tem %d tentativas para adivinhar o número certo.%n", tentativas);

        while (tentativas > 0) {
            System.out.print("Digite seu chute: ");
            int chute = scanner.nextInt();
            tentativas--;
            String palavra = (tentativas == 1) ? "tentativa" : "tentativas";

            if (chute > numeroSecreto) {
                System.out.println("O seu chute é maior que o número secreto.");
            } else if (chute < numeroSecreto) {
                System.out.println("O seu chute é menor que o número secreto.");
            } else {
                System.out.printf("Parabéns, você acertou!! Ainda sobraram %d %s.%n", tentativas, palavra);
                break;
            }

            if (tentativas == 0) {
                System.out.println("Suas tentativas acabaram! O número era " + numeroSecreto);
            } else {
                System.out.printf("Você ainda tem %d %s.%n", tentativas, palavra);
            }
        }

        scanner.close();
    }
}
