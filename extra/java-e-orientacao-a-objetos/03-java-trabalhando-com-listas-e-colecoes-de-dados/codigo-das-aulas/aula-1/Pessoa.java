public class Pessoa {
    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }

    public Pessoa (String nome, int idade) {
        this.setNome(nome);
        this.setIdade(idade);
    }           

    public void setNome (String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException ("nome não pode ser vazio");
        }
        this.nome = nome;
    }
    
    public int getIdade () {
        return idade;
    }

    public void setIdade (int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException ("idade não aceita: " + idade);
        }
        this.idade = idade;
    }

    @Override
    public String toString() {
    return "Pessoa{nome='" + nome + "', idade=" + idade + "}";
    }
    

}