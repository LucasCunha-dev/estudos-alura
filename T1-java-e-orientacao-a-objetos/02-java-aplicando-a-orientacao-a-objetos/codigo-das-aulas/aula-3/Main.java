import br.com.alura.screenmatch.modelo.Filme;
import br.com.alura.screenmatch.modelo.Serie;
import br.com.alura.screenmatch.modelo.ModeloCarro;

public class Main {
    public static void main(String[] args) {
        Filme meuFilme = new Filme();
        meuFilme.setNome("O Poderoso Chefão");
        meuFilme.setAnoDeLancamento(1972);
        meuFilme.setDuracaoEmMinutos(175);
        meuFilme.setIncluidoNoPlano(true);
        meuFilme.setDiretor("Francis Ford Coppola");

        meuFilme.exibeFichaTecnica();
        System.out.println("Diretor: " + meuFilme.getDiretor());

        meuFilme.avalia(8);
        meuFilme.avalia(10);
        System.out.println("Média das avaliações: " + meuFilme.pegaMedia());

        System.out.println();
        System.out.println("========= Série =========");

        Serie lost = new Serie();
        lost.setNome("Lost");
        lost.setAnoDeLancamento(2004);
        lost.setIncluidoNoPlano(true);
        lost.setTemporadas(6);
        lost.setEpisodiosPorTemporada(10);
        lost.setMinutosPorEpisodio(50);
        lost.setAtiva(false);

        lost.exibeFichaTecnica(); // método herdado de Titulo
        System.out.println("Ativa: " + lost.isAtiva());
        System.out.println("Para maratonar Lost: " + lost.getDuracaoEmMinutos() + " minutos"); // 3000

        ModeloCarro carro1 = new ModeloCarro();

        carro1.setModelo("sedan");
        carro1.setCor("vermelho");
        carro1.setNome("ora");
        carro1.setPrecoAnos(120000,100000,90000);
        carro1.setVelocidadeMaxima(170);
        carro1.setEspacoParaPessoas(5);

        System.out.println();
        System.out.println("========= Carro =========");
        carro1.exibirFicha(); // versão sobrescrita em ModeloCarro



    }
}
