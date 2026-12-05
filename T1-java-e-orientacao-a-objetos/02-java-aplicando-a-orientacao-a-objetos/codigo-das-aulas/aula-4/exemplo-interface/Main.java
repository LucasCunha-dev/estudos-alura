public class Main {
    public static void main(String[] args) {
        Filme chefao = new Filme("O Poderoso Chefão", 1972, 175, 10);
        Serie lost = new Serie("Lost", 2004, 6, 10, 50);
        Podcast podcast = new Podcast("Ana", 5000);

        System.out.println("===== 1) POLIMORFISMO COM HERANÇA =====");
        // A variável é do tipo Titulo, mas guarda um Filme e uma Serie.
        Titulo[] titulos = { chefao, lost };
        for (Titulo t : titulos) {
            // O mesmo comando "exibeFichaTecnica()"...
            // ...mas cada objeto responde do SEU jeito (getDuracaoEmMinutos sobrescrito).
            t.exibeFichaTecnica();
        }

        System.out.println();
        System.out.println("===== 2) POLIMORFISMO COM INTERFACE =====");
        Recomendador recomendador = new Recomendador();

        System.out.print(chefao.getNome() + ": ");
        recomendador.avalia(chefao);   // Filme é Classificavel

        System.out.print("Podcast da " + podcast.getApresentador() + ": ");
        recomendador.avalia(podcast);  // Podcast também é Classificavel

        // recomendador.avalia(lost);  // ERRO DE COMPILAÇÃO! Serie não implementa Classificavel.
    }
}
