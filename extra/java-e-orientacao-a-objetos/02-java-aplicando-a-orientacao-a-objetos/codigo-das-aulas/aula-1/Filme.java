public class Filme {
    String nome;
    int anoDeLancamento;
    double notaFilme;
    int minutosFilme;
    double somaDaAvaliacao;
    int totalDeAvaliacao;
    boolean incluidoNoPlano;


    // método 
    void exibirFicha(){
        System.out.println("o nome do filme é " + nome);
        System.out.println("o ano de lançamento é " + anoDeLancamento);
        System.out.println("a nota do filme é " + notaFilme);
        System.out.println("o filme tem " + minutosFilme + " minutos");
        System.out.println("A soma de avaliação é " + somaDaAvaliacao);
        System.out.println("O total de avaliação é " + totalDeAvaliacao);
        if (incluidoNoPlano ){
            System.out.printf("Esse filme está incluído no plano %n %n");
        } else {
            System.out.printf("Esse filme não está incluído no plano %n %n");
        }
    }
    void avalia(double nota) {
        somaDaAvaliacao += nota;
        totalDeAvaliacao ++; 
    }
    double retornaMedia() {
        return somaDaAvaliacao / totalDeAvaliacao; 
    }
    


}
