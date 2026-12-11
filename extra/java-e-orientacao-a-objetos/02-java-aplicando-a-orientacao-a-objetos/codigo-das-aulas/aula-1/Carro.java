public class Carro {
    String modelo;
    int anoDeLancamento;
    String cor;
    int anoAtual = 2026;

    void mostrarFicha() {
        int idadeCarro = anoAtual - anoDeLancamento;
        System.out.printf("O carro %s é da cor %s, foi lançado em %d e tem %d anos!%n",
            modelo, cor, anoDeLancamento, idadeCarro);
    }

}
