package exercicios_praticos.exercicio1;

public class TesteBiblioteca {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE BIBLIOTECA - TESTE COMPLETO ===\n");

        Biblioteca biblioteca = new Biblioteca();

        // 1. Cadastrar livros
        System.out.println("1. CADASTRANDO LIVROS:");
        System.out.println("----------------------");
        try {
            biblioteca.cadastrarLivro("Clean Code", "Robert C. Martin", "9780132350884", 2008);
            System.out.println("Livro 'Clean Code' cadastrado com sucesso");

            biblioteca.cadastrarLivro("Effective Java", "Joshua Bloch", "9780134685991", 2018);
            System.out.println("Livro 'Effective Java' cadastrado com sucesso");

            biblioteca.cadastrarLivro("Arquitetura Limpa", "Robert C. Martin", "9788576082675", 2017);
            System.out.println("Livro 'Arquitetura Limpa' cadastrado com sucesso");

            biblioteca.cadastrarLivro("Java: The Complete Reference", "Herbert Schildt", "9781260440249", 2018);
            System.out.println("Livro 'Java: The Complete Reference' cadastrado com sucesso");

        } catch (Exception e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }

        // 2. Listar todos os livros
        System.out.println("\n2. LISTANDO TODOS OS LIVROS:");
        System.out.println("----------------------------");
        for (Livro livro : biblioteca.listarTodos()) {
            System.out.println("- " + livro.getTitulo() + " - " + livro.getAutor() +
                    " (" + livro.getAno() + ") - ISBN: " + livro.getIsbn() +
                    " - Status: " + (livro.isEmprestado() ? "EMPRESTADO" : "DISPONIVEL"));
        }

        // 3. Consultar disponibilidade
        System.out.println("\n3. CONSULTANDO DISPONIBILIDADE:");
        System.out.println("--------------------------------");
        String[] isbns = { "9780132350884", "9780134685991", "9789999999999" };
        for (String isbn : isbns) {
            boolean disponivel = biblioteca.estaDisponivel(isbn);
            System.out.println("ISBN " + isbn + ": " + (disponivel ? "DISPONIVEL" : "NAO DISPONIVEL"));
        }

        // 4. Emprestar livros
        System.out.println("\n4. EMPRESTANDO LIVROS:");
        System.out.println("----------------------");
        String[] livrosParaEmprestar = { "9780132350884", "9780134685991", "9789999999999" };
        for (String isbn : livrosParaEmprestar) {
            boolean sucesso = biblioteca.emprestar(isbn);
            System.out.println("Emprestando ISBN " + isbn + ": " +
                    (sucesso ? "SUCESSO" : "FALHOU (nao existe ou ja emprestado)"));
        }

        // 5. Tentar emprestar livro já emprestado
        System.out.println("\n5. TENTANDO EMPRESTAR LIVRO JA EMPRESTADO:");
        System.out.println("------------------------------------------");
        boolean tentativa = biblioteca.emprestar("9780132350884");
        System.out.println("Tentativa de emprestimo duplo: " +
                (tentativa ? "SUCESSO" : "FALHOU (correto - ja estava emprestado)"));

        // 6. Listar livros por autor
        System.out.println("\n6. LISTANDO LIVROS POR AUTOR:");
        System.out.println("-----------------------------");
        String[] autores = { "Robert C. Martin", "Joshua Bloch", "Autor Inexistente" };
        for (String autor : autores) {
            System.out.println("\nLivros de '" + autor + "':");
            var livrosDoAutor = biblioteca.listarPorAutor(autor);
            if (livrosDoAutor.isEmpty()) {
                System.out.println("  Nenhum livro encontrado");
            } else {
                for (Livro livro : livrosDoAutor) {
                    System.out.println("  - " + livro.getTitulo() + " (" + livro.getAno() + ") - " +
                            (livro.isEmprestado() ? "EMPRESTADO" : "DISPONIVEL"));
                }
            }
        }

        // 7. Devolver livros
        System.out.println("\n7. DEVOLVENDO LIVROS:");
        System.out.println("---------------------");
        String[] livrosParaDevolver = { "9780132350884", "9780134685991", "9789999999999" };
        for (String isbn : livrosParaDevolver) {
            boolean sucesso = biblioteca.devolver(isbn);
            System.out.println("Devolvendo ISBN " + isbn + ": " +
                    (sucesso ? "SUCESSO" : "FALHOU (nao existe ou nao estava emprestado)"));
        }

        // 8. Status final
        System.out.println("\n8. STATUS FINAL DOS LIVROS:");
        System.out.println("---------------------------");
        for (Livro livro : biblioteca.listarTodos()) {
            System.out.println("- " + livro.getTitulo() + " - Status: " +
                    (livro.isEmprestado() ? "EMPRESTADO" : "DISPONIVEL"));
        }

        // 9. Teste de validação (ISBN duplicado)
        System.out.println("\n9. TESTE DE VALIDAÇÃO (ISBN DUPLICADO):");
        System.out.println("----------------------------------------");
        try {
            biblioteca.cadastrarLivro("Livro Duplicado", "Autor Teste", "9780132350884", 2023);
            System.out.println("ERRO: Deveria ter falhado ao cadastrar ISBN duplicado");
        } catch (IllegalArgumentException e) {
            System.out.println("CORRETO: " + e.getMessage());
        }

        System.out.println("\n=== TESTE CONCLUÍDO ===");
    }
}
