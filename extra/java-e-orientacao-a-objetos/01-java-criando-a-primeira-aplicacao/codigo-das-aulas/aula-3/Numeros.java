import java.util.Scanner;

public class Numeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("me informe um numero e direi se ele é negativo ou positivo");
        double numero = scanner.nextDouble();

        if (numero >= 0) {
            System.out.println("o numero é positivo");
        } else {
            System.out.println("o número é negativo");
        }

        scanner.close();
    }
}