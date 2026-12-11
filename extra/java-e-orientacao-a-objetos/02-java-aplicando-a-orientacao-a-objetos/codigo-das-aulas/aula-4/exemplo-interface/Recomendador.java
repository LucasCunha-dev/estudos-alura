// Esta classe NÃO conhece Filme nem Podcast.
// Ela só conhece o CONTRATO Classificavel.
public class Recomendador {

    public void avalia(Classificavel item) {
        if (item.getClassificacao() >= 4) {
            System.out.println("Está em alta! Recomendado.");
        } else {
            System.out.println("Coloque na sua lista para depois.");
        }
    }
}
