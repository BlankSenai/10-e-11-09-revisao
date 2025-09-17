package exercicios_praticos.exercicio3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaVendas {
    private final Map<String, Produto> catalogo = new HashMap<>();
    private final List<Venda> vendas = new ArrayList<>();

    // Cadastro e estoque
    public void cadastrarProduto(Produto p) {
        catalogo.put(p.getCodigo(), p);
    }

    public Produto buscarProduto(String codigo) {
        return catalogo.get(codigo);
    }

    public boolean adicionarEstoque(String codigo, int qtd) {
        Produto p = catalogo.get(codigo);
        if (p == null) return false;
        p.adicionarEstoque(qtd);
        return true;
    }

    // Realiza venda (baixa estoque)
    public Venda realizarVenda(String idVenda, Map<String, Integer> itensPorCodigo) {
        // valida disponibilidade
        for (Map.Entry<String, Integer> e : itensPorCodigo.entrySet()) {
            Produto p = catalogo.get(e.getKey());
            int qtd = e.getValue();
            if (p == null) throw new IllegalArgumentException("produto inexistente: " + e.getKey());
            if (p.getEstoque() < qtd) throw new IllegalArgumentException("estoque insuficiente: " + p.getNome());
        }

        // realiza baixa e monta venda
        Venda venda = new Venda(idVenda);
        for (Map.Entry<String, Integer> e : itensPorCodigo.entrySet()) {
            Produto p = catalogo.get(e.getKey());
            int qtd = e.getValue();
            p.removerEstoque(qtd);
            venda.adicionarItem(new ItemVenda(p, qtd));
        }
        vendas.add(venda);
        return venda;
    }

    // Relatorios
    public BigDecimal totalFaturado() {
        BigDecimal total = BigDecimal.ZERO;
        for (Venda v : vendas) {
            total = total.add(v.getTotal());
        }
        return total;
    }

    public Map<String, Integer> itensVendidosPorProduto() {
        Map<String, Integer> mapa = new HashMap<>();
        for (Venda v : vendas) {
            v.getItens().forEach(item -> {
                String codigo = item.getProduto().getCodigo();
                mapa.put(codigo, mapa.getOrDefault(codigo, 0) + item.getQuantidade());
            });
        }
        return mapa;
    }

    public List<Venda> getVendas() { return new ArrayList<>(vendas); }
}


