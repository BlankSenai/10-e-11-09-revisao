package exercicios_praticos.exercicio3;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Venda {
    private final String id;
    private final LocalDateTime dataHora;
    private final List<ItemVenda> itens = new ArrayList<>();

    public Venda(String id) {
        this.id = id;
        this.dataHora = LocalDateTime.now();
    }

    public String getId() { return id; }
    public LocalDateTime getDataHora() { return dataHora; }
    public List<ItemVenda> getItens() { return Collections.unmodifiableList(itens); }

    public void adicionarItem(ItemVenda item) {
        itens.add(item);
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemVenda item : itens) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }
}


