public class Musica {
    String titulo;
    String artista;
    int anoLancamento;
    double avaliacao; 
    int numAvaliacoes;
    double somaAvaliacao;

    void exibirFichaTecnica() {
        System.out.println("Título: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Ano de lançamento: " + anoLancamento);
        System.out.println("Avaliação: " + pegarMedia());
        System.out.println("Número de avaliações: " + numAvaliacoes);
    }

    void avaliar (double nota) {
        somaAvaliacao += nota;
        numAvaliacoes ++;  
    }
    double pegarMedia () {
        if (numAvaliacoes == 0){
            return 0;
        }
        return somaAvaliacao / numAvaliacoes;
    }

}
