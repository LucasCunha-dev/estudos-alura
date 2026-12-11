public class Principal {
    public static void main(String[] args) {
        Filme meuFilme = new Filme();
        meuFilme.nome = "Planetas dos macacos";
        meuFilme.anoDeLancamento = 2002;
        meuFilme.notaFilme = 10;
        meuFilme.minutosFilme = 187;
        meuFilme.incluidoNoPlano = true;

        meuFilme.avalia(10);
        meuFilme.avalia(8);
        meuFilme.avalia(5);
        System.out.println(meuFilme.somaDaAvaliacao);
        System.out.println(meuFilme.totalDeAvaliacao);
        meuFilme.exibirFicha();

        Pessoa pessoa1 = new Pessoa();

        pessoa1.anoDeNascimento = 2006;
        pessoa1.estuda = "engenharia de software";
        pessoa1.idade = 20;
        pessoa1.nome ="Lucas";

        pessoa1.apresentacao();

        Calculadora calculadora1 = new Calculadora();

        System.out.println(calculadora1.soma(2, 3));
        System.out.println(calculadora1.subtracao(10, 4));
        System.out.println(calculadora1.mult(3, 4));
        System.out.println(calculadora1.div(10, 2));
        System.out.println(calculadora1.dobro(5));

        Musica musica1 = new Musica();
        musica1.titulo = "Bohemian Rhapsody";
        musica1.artista = "Queen";
        musica1.anoLancamento = 1975;

        // void: só executa, não dá para guardar nada
        musica1.avaliar(10);
        musica1.avaliar(8);

        // double: devolve um valor, e eu guardo numa variável
        double media = musica1.pegarMedia();
        System.out.println("Média guardada na variável: " + media);

        // double: usando o valor direto em uma conta
        System.out.println("Média x 2: " + (musica1.pegarMedia() * 2));

        // void: só mostra a ficha
        musica1.exibirFichaTecnica();

    } 
    
}