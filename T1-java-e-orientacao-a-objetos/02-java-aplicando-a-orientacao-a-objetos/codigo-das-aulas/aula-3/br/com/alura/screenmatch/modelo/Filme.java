package br.com.alura.screenmatch.modelo;

// Filme "é um" Titulo: herda nome, ano, duração, avaliações...
// e acrescenta só o que é próprio de filme.
public class Filme extends Titulo {
    private String diretor;

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }
}
