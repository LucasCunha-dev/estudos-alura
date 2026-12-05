// CLASSE MÃE (superclasse)
// Tudo que é comum a Filme e Serie fica aqui, para não repetir código.
public class Titulo {
    private String nome;
    private int anoDeLancamento;

    public Titulo(String nome, int anoDeLancamento) {
        this.nome = nome;
        this.anoDeLancamento = anoDeLancamento;
    }

    public String getNome() {
        return nome;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    // Cada tipo de título calcula a duração de um jeito.
    // As filhas vão SOBRESCREVER este método.
    public int getDuracaoEmMinutos() {
        return 0;
    }

    public void exibeFichaTecnica() {
        System.out.println(nome + " (" + anoDeLancamento + ") - " + getDuracaoEmMinutos() + " min");
    }
}
