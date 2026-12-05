// Podcast NÃO é um Titulo (não tem extends Titulo).
// Mesmo assim, ele pode assinar o mesmo contrato que o Filme.
// É AQUI que a interface mostra sua força: classes sem parentesco
// podem ser tratadas do mesmo jeito.
public class Podcast implements Classificavel {
    private String apresentador;
    private int curtidas;

    public Podcast(String apresentador, int curtidas) {
        this.apresentador = apresentador;
        this.curtidas = curtidas;
    }

    public String getApresentador() {
        return apresentador;
    }

    // O Podcast cumpre o contrato do SEU jeito: usando curtidas
    @Override
    public int getClassificacao() {
        if (curtidas > 1000) {
            return 5;
        }
        return 2;
    }
}
