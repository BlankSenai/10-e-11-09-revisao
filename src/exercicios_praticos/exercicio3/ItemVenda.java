package exercicios_praticos.exercicio3;

import java.math.BigDecimal;

public class ItemVenda {
    private final Produto produto;
    private final int quantidade;

    public ItemVenda(Produto produto, int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("quantidade invalida");
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }

    public BigDecimal getSubtotal() {
        return produto.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }
}


