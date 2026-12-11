
public class Item {
    private String codigo = "L01";
    private String titulo;
    private int ano;
    private boolean emprestado = false;

    public Item(String titulo, int ano) {
    this.setTitulo(titulo);
    this.setAno(ano);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if(titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("titulo não aceito");
        }
        this.titulo = titulo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if(ano < 1500 || ano >2026) {
            throw new IllegalArgumentException("laço temporal permitido 1500-2026");
        }
        this.ano = ano;
    }
    
    public String getCodigo() {
        if(emprestado) {
            return codigo = "Emprestado";
        }
        return codigo = "disponivel";
        
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public boolean getEmprestado() {
        return emprestado;
    }

    public void setEmprestado(boolean emprestado) {
        this.emprestado = emprestado;
    }

    @Override
    public String toString() {
        return  codigo + " | " + titulo + " (" + ano + ") | " + emprestado;
    }


}