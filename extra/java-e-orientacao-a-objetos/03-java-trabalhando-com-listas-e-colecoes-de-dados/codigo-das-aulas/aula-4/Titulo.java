public class Titulo implements Comparable<Titulo> {
    private String nome;
    private int anoDeLancamento;
    private double totalAvaliacao;
    private int duracaoEmMinutos;
    private int quantidadeAvaliacao;


    public Titulo(String nome, int anoDeLancamento) {
        this.setNome(nome);
        this.setAnoDeLancamento(anoDeLancamento);
    }

    public String getNome() {
        return nome;
    } 

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome n pode ser branco");
        }
        this.nome = nome;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void avaliar(double nota) {
        if (nota < 0 || nota > 10) {
            throw new  IllegalArgumentException("nota nao pode ser menor que 0 ou mair que 10");
        } else {
            totalAvaliacao += nota;
            quantidadeAvaliacao ++;
        }
    }

    public double pegaMedia() { 
        if (totalAvaliacao == 0 || quantidadeAvaliacao == 0) {
            System.out.println("ainda n foi avaliado");
        }
        return totalAvaliacao / quantidadeAvaliacao;
    }

    @Override
    public String toString() {
        return "nome: " + nome + "ano de lançamwnto: " + anoDeLancamento;
    }

    @Override
    public int compareTo(Titulo outrTitulo) {
        return  this.nome.compareTo(outrTitulo.getNome());
    }

}