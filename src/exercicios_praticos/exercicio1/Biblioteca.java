package exercicios_praticos.exercicio1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Biblioteca {
    private final List<Livro> acervo = new ArrayList<>();

    // Cadastrar livro
    public void cadastrarLivro(String titulo, String autor, String isbn, int ano) {
        Objects.requireNonNull(titulo, "titulo obrigatorio");
        Objects.requireNonNull(autor, "autor obrigatorio");
        Objects.requireNonNull(isbn, "isbn obrigatorio");

        if (buscarPorIsbn(isbn) != null) {
            throw new IllegalArgumentException("ISBN ja cadastrado: " + isbn);
        }
        acervo.add(new Livro(titulo, autor, isbn, ano));
    }

    // Emprestar livro por ISBN
    public boolean emprestar(String isbn) {
        Livro livro = buscarPorIsbn(isbn);
        if (livro == null)
            return false;
        if (livro.isEmprestado())
            return false;
        livro.marcarEmprestado();
        return true;
    }

    // Devolver livro por ISBN
    public boolean devolver(String isbn) {
        Livro livro = buscarPorIsbn(isbn);
        if (livro == null)
            return false;
        if (!livro.isEmprestado())
            return false;
        livro.marcarDevolvido();
        return true;
    }

    // Consultar disponibilidade por ISBN
    public boolean estaDisponivel(String isbn) {
        Livro livro = buscarPorIsbn(isbn);
        return livro != null && !livro.isEmprestado();
    }

    // Listar livros por autor (copia imutavel)
    public List<Livro> listarPorAutor(String autor) {
        List<Livro> filtrados = acervo.stream()
                .filter(l -> l.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
        return Collections.unmodifiableList(filtrados);
    }

    // Listar todos
    public List<Livro> listarTodos() {
        return Collections.unmodifiableList(acervo);
    }

    // buscar auxiliar
    private Livro buscarPorIsbn(String isbn) {
        for (Livro l : acervo) {
            if (l.getIsbn().equals(isbn))
                return l;
        }
        return null;
    }
}
