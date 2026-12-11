public class Livro extends Item{
    private String autor;
    private int paginas;

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if(autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("autor não pode ser em branco");
        }
        this.autor = autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if(paginas <= 0) {
            throw new IllegalArgumentException("Não aceita paginas negativas ou nula");
        }
        this.paginas = paginas;
    }

    public Livro(String titulo, int ano, String autor, int paginas) {
        super(titulo, ano);
        this.getAutor();
        this.getPaginas();
    }
}
