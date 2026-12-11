// Filme É UM Titulo (herança: extends)
// e também SABE SE CLASSIFICAR (interface: implements)
public class Filme extends Titulo implements Classificavel {
    private int duracaoEmMinutos;
    private int nota; // de 0 a 10

    public Filme(String nome, int ano, int duracaoEmMinutos, int nota) {
        super(nome, ano); // chama o construtor de Titulo
        this.duracaoEmMinutos = duracaoEmMinutos;
        this.nota = nota;
    }

    // SOBRESCRITA: troca o comportamento herdado de Titulo
    @Override
    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    // Cumprindo o contrato da interface Classificavel
    @Override
    public int getClassificacao() {
        return nota / 2; // transforma nota 0-10 em estrelas 0-5
    }
}
