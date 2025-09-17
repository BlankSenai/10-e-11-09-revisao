package exercicios_praticos.exercicio1;

public class Livro {
    private final String titulo;
    private final String autor;
    private final String isbn;
    private final int ano;
    private boolean emprestado;

    public Livro(String titulo, String autor, String isbn, int ano) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.ano = ano;
        this.emprestado = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getAno() {
        return ano;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public void marcarEmprestado() {
        this.emprestado = true;
    }

    public void marcarDevolvido() {
        this.emprestado = false;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                ", ano=" + ano +
                ", emprestado=" + emprestado +
                '}';
    }
}
