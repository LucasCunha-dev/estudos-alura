// Serie É UM Titulo, mas NÃO implementa Classificavel.
// Ou seja: herda tudo de Titulo, mas não assinou o contrato.
public class Serie extends Titulo {
    private int temporadas;
    private int episodiosPorTemporada;
    private int minutosPorEpisodio;

    public Serie(String nome, int ano, int temporadas, int episodiosPorTemporada, int minutosPorEpisodio) {
        super(nome, ano);
        this.temporadas = temporadas;
        this.episodiosPorTemporada = episodiosPorTemporada;
        this.minutosPorEpisodio = minutosPorEpisodio;
    }

    // SOBRESCRITA: a série calcula a duração de outro jeito
    @Override
    public int getDuracaoEmMinutos() {
        return temporadas * episodiosPorTemporada * minutosPorEpisodio;
    }
}
