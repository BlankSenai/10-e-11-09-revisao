package exercicios_praticos.exercicio3;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public class TesteVendas {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE VENDAS - TESTE COMPLETO ===\n");

        SistemaVendas sistema = new SistemaVendas();

        // 1. Cadastrar produtos
        System.out.println("1. CADASTRANDO PRODUTOS:");
        System.out.println("------------------------");
        sistema.cadastrarProduto(new Produto("P01", "Teclado", new BigDecimal("120.00"), 10));
        System.out.println("Produto P01 cadastrado");
        sistema.cadastrarProduto(new Produto("P02", "Mouse", new BigDecimal("80.00"), 15));
        System.out.println("Produto P02 cadastrado");
        sistema.cadastrarProduto(new Produto("P03", "Monitor", new BigDecimal("900.00"), 5));
        System.out.println("Produto P03 cadastrado");

        // 2. Listar catalogo inicial
        System.out.println("\n2. LISTANDO CATALOGO INICIAL:");
        System.out.println("-----------------------------");
        listarCatalogo(sistema);

        // 3. Repor estoque
        System.out.println("\n3. REPOSICAO DE ESTOQUE:");
        System.out.println("------------------------");
        sistema.adicionarEstoque("P03", 2);
        System.out.println("Estoque de P03 acrescido em 2 unidades");
        listarCatalogo(sistema);

        // 4. Venda 1
        System.out.println("\n4. REALIZANDO VENDA 1:");
        System.out.println("----------------------");
        Map<String, Integer> itens1 = new LinkedHashMap<>();
        itens1.put("P01", 2);
        itens1.put("P02", 1);
        var v1 = sistema.realizarVenda("V001", itens1);
        System.out.println("Venda " + v1.getId() + " total: R$" + v1.getTotal());
        listarCatalogo(sistema);

        // 5. Venda 2
        System.out.println("\n5. REALIZANDO VENDA 2:");
        System.out.println("----------------------");
        Map<String, Integer> itens2 = new LinkedHashMap<>();
        itens2.put("P03", 2);
        itens2.put("P02", 3);
        var v2 = sistema.realizarVenda("V002", itens2);
        System.out.println("Venda " + v2.getId() + " total: R$" + v2.getTotal());
        listarCatalogo(sistema);

        // 6. Relatorios
        System.out.println("\n6. RELATORIOS:");
        System.out.println("--------------");
        System.out.println("Total faturado: R$" + sistema.totalFaturado());
        System.out.println("Itens vendidos por produto:");
        for (var e : sistema.itensVendidosPorProduto().entrySet()) {
            System.out.println("- " + e.getKey() + ": " + e.getValue());
        }

        // 7. Validacao: venda com estoque insuficiente
        System.out.println("\n7. VALIDACAO DE ESTOQUE INSUFICIENTE:");
        System.out.println("------------------------------------");
        try {
            Map<String, Integer> itens3 = new LinkedHashMap<>();
            itens3.put("P03", 1000);
            sistema.realizarVenda("V003", itens3);
            System.out.println("ERRO: Deveria ter falhado por estoque insuficiente");
        } catch (IllegalArgumentException e) {
            System.out.println("CORRETO: " + e.getMessage());
        }

        // 8. Estoque final
        System.out.println("\n8. ESTOQUE FINAL:");
        System.out.println("-----------------");
        listarCatalogo(sistema);

        System.out.println("\n=== TESTE CONCLUIDO ===");
    }

    private static void listarCatalogo(SistemaVendas sistema) {
        // imprime produtos em ordem de insercao quando possivel (LinkedHashMap seria no catalogo)
        // aqui iteramos por vendas para nao expor estrutura; como nao ha acesso direto, simulamos com codigos conhecidos
        // em um sistema real, haveria getCatalogo() somente-leitura
        String[] codigos = { "P01", "P02", "P03" };
        for (String codigo : codigos) {
            Produto p = sistema.buscarProduto(codigo);
            if (p != null) {
                System.out.println("- " + p);
            }
        }
    }
}


