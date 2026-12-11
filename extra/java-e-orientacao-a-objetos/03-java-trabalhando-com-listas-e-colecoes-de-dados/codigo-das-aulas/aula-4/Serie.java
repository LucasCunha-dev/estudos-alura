public class Serie extends Titulo {
    private int temporadas;
    private int episodios;
    private int minutosPorEpisodios;

    public Serie (String nome, int anoDeLancamento){
        super(nome, anoDeLancamento);
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getMinutosPorEpisodios() {
        return minutosPorEpisodios;
    }
    
    public void setMinutosPorEpisodios(int minutosPorEpisodios) {
        this.minutosPorEpisodios = minutosPorEpisodios;
    }

    @Override
    public int getDuracaoEmMinutos() {
        return temporadas * episodios * minutosPorEpisodios;
    }

    @Override
    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
    }
    
    @Override
    public String toString() {
        return "nome: " + getNome() + " | ano de lançamento: " + getAnoDeLancamento();
    }
}
