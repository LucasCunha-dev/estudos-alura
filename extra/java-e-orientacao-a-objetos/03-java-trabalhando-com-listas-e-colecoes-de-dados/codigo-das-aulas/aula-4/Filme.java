public class Filme extends Titulo{
    public String diretor;

    public Filme(String nome, int anoDeLancamento, String diretor) {
        super(nome, anoDeLancamento);
        this.setDiretor(diretor);
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    @Override
    public String toString() {
        return "nome: " + getNome() + " | ano de lançamento: " + getAnoDeLancamento() + " | diretor: " + diretor;
    }

}