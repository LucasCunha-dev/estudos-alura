import br.com.alura.screenmatch.modelos.ContaBancaria;
import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.IdadePessoa;
import br.com.alura.screenmatch.modelos.Produto;
import br.com.alura.screenmatch.modelos.Aluno;
import br.com.alura.screenmatch.modelos.Livro;

public class Main {
    public static void main(String[] args) {
        Filme meuFilme = new Filme();
        meuFilme.setNome("O Poderoso Chefão");
        meuFilme.setAnoDeLancamento(1972);
        meuFilme.setDuracaoEmMinutos(175);
        meuFilme.setIncluidoNoPlano(true);

        meuFilme.exibeFichaTecnica();

        meuFilme.avalia(8);
        meuFilme.avalia(5);
        meuFilme.avalia(10);
        meuFilme.avalia(50); // nota inválida: não entra na conta

        System.out.println("Total de avaliações: " + meuFilme.getTotalDeAvaliacoes());
        System.out.println("Média das avaliações: " + meuFilme.pegaMedia());

        System.out.println();
        System.out.println("========= Conta bancária =========");

        ContaBancaria minhaConta = new ContaBancaria();
        minhaConta.setTitular("Lucas");
        minhaConta.setNumeroConta(12345);

        System.out.println("Titular: " + minhaConta.getTitular());
        System.out.println("Número da conta: " + minhaConta.getNumeroConta());
        System.out.println("Saldo inicial: " + minhaConta.getSaldo());

        minhaConta.depositar(1000);
        System.out.println("Depositou 1000. Saldo: " + minhaConta.getSaldo());

        minhaConta.sacar(300);
        System.out.println("Sacou 300. Saldo: " + minhaConta.getSaldo());

        minhaConta.sacar(5000); // saldo insuficiente: não deve sacar
        minhaConta.depositar(-50); // valor inválido: não deve depositar
        minhaConta.sacar(0); // valor inválido: não deve sacar

        System.out.println("Saldo final: " + minhaConta.getSaldo());

        System.out.println();
        System.out.println("========= Idade da pessoa =========");

        IdadePessoa pessoa1 = new IdadePessoa();
        pessoa1.setNome("Ana");
        pessoa1.setIdade(25);
        pessoa1.verificarIdade(); // maior de idade

        IdadePessoa pessoa2 = new IdadePessoa();
        pessoa2.setNome("Pedro");
        pessoa2.setIdade(15);
        pessoa2.verificarIdade(); // menor de idade

        IdadePessoa pessoa3 = new IdadePessoa();
        pessoa3.setNome("Maria");
        pessoa3.setIdade(18);
        pessoa3.verificarIdade(); // exatamente 18: maior de idade

        pessoa3.setIdade(-5); // idade inválida: não deve mudar
        System.out.println("Idade de " + pessoa3.getNome() + " continua: " + pessoa3.getIdade());

        System.out.println();
        System.out.println("========= Produto =========");

        Produto produto = new Produto();
        produto.setNome("Fone de ouvido");
        produto.setPreco(200);

        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço: " + produto.getPreco());
        System.out.println("Com 10% de desconto: " + produto.desconto(10)); // 180
        System.out.println("Com 50% de desconto: " + produto.desconto(50)); // 100
        System.out.println("Com 0% de desconto: " + produto.desconto(0)); // 200
        System.out.println("Com 100% de desconto: " + produto.desconto(100)); // 0

        System.out.println("Com 150% de desconto: " + produto.desconto(150)); // inválido: devolve o preço cheio
        System.out.println("Com -10% de desconto: " + produto.desconto(-10)); // inválido: devolve o preço cheio

        produto.setPreco(-30); // preço inválido: não deve mudar
        System.out.println("Preço continua: " + produto.getPreco());

        System.out.println();
        System.out.println("=== Aluno ===");

        Aluno aluno = new Aluno();
        aluno.setNome("Lucas");
        System.out.println("Média sem notas: " + aluno.calcularMedia()); // 0

        aluno.adicionarNota(7);
        aluno.adicionarNota(8.5);
        aluno.adicionarNota(9);
        aluno.adicionarNota(6.5);
        aluno.adicionarNota(12); // nota inválida: não entra na conta

        System.out.println("Aluno: " + aluno.getNome());
        System.out.println("Quantidade de notas: " + aluno.getTotalDeNotas());
        System.out.println("Média: " + aluno.calcularMedia()); // 7.75

        System.out.println();
        System.out.println("=== Livro ===");

        Livro livro = new Livro();
        livro.setTitulo("Dom Casmurro");
        livro.setAutor("Machado de Assis");
        livro.exibirDetalhes();
    }
}
