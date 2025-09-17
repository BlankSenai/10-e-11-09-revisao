package exercicios_praticos.exercicio3;

import java.math.BigDecimal;
import java.util.Objects;

public class Produto {
    private final String codigo;
    private final String nome;
    private final BigDecimal preco; // imutavel para evitar alteracao inesperada
    private int estoque;            // quantidade em estoque

    public Produto(String codigo, String nome, BigDecimal preco, int estoque) {
        this.codigo = Objects.requireNonNull(codigo, "codigo obrigatorio");
        this.nome = Objects.requireNonNull(nome, "nome obrigatorio");
        this.preco = Objects.requireNonNull(preco, "preco obrigatorio");
        if (estoque < 0) throw new IllegalArgumentException("estoque negativo");
        this.estoque = estoque;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    public void adicionarEstoque(int qtd) {
        if (qtd < 0) throw new IllegalArgumentException("quantidade negativa");
        estoque += qtd;
    }

    public boolean removerEstoque(int qtd) {
        if (qtd <= 0) return false;
        if (estoque < qtd) return false;
        estoque -= qtd;
        return true;
    }

    @Override
    public String toString() {
        return codigo + " - " + nome + " R$" + preco + " (estoque: " + estoque + ")";
    }
}


