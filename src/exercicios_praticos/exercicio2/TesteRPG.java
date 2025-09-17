package exercicios_praticos.exercicio2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TesteRPG {
    private final List<Personagem> personagens = new ArrayList<>();

    public static void main(String[] args) {
        new TesteRPG().executar();
    }

    private void executar() {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== RPG - MENU ===");
                System.out.println("1) Criar personagem");
                System.out.println("2) Listar personagens");
                System.out.println("3) Iniciar batalha");
                System.out.println("4) Curar todos");
                System.out.println("0) Sair");
                System.out.print("Escolha: ");
                String opcao = sc.nextLine().trim();

                switch (opcao) {
                    case "1": criarPersonagem(sc); break;
                    case "2": listarPersonagens(); break;
                    case "3": iniciarBatalha(sc); break;
                    case "4": curarTodos(); break;
                    case "0": System.out.println("Saindo..."); return;
                    default: System.out.println("Opcao invalida");
                }
            }
        }
    }

    private void criarPersonagem(Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();

        System.out.println("Classe: 1) Guerreiro  2) Mago  3) Arqueiro");
        System.out.print("Escolha a classe: ");
        String cls = sc.nextLine().trim();

        Personagem p;
        switch (cls) {
            case "1": p = new Guerreiro(nome); break;
            case "2": p = new Mago(nome); break;
            case "3": p = new Arqueiro(nome); break;
            default: System.out.println("Classe invalida"); return;
        }
        personagens.add(p);
        System.out.println("Criado: " + p);
    }

    private void listarPersonagens() {
        if (personagens.isEmpty()) {
            System.out.println("Nenhum personagem criado");
            return;
        }
        for (int i = 0; i < personagens.size(); i++) {
            System.out.println((i) + ") " + personagens.get(i));
        }
    }

    private void iniciarBatalha(Scanner sc) {
        if (personagens.size() < 2) {
            System.out.println("Crie pelo menos dois personagens");
            return;
        }
        listarPersonagens();
        try {
            System.out.print("Indice do atacante: ");
            int iA = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Indice do defensor: ");
            int iD = Integer.parseInt(sc.nextLine().trim());
            if (iA == iD || iA < 0 || iD < 0 || iA >= personagens.size() || iD >= personagens.size()) {
                System.out.println("Indices invalidos");
                return;
            }
            Personagem a = personagens.get(iA);
            Personagem d = personagens.get(iD);
            Batalha.ResultadoBatalha r = Batalha.lutar(a, d);
            System.out.println(r.log);
            System.out.println("Vencedor: " + r.vencedor.getNome() + ", XP +" + r.experienciaGanha);
            System.out.println("Status apos batalha:");
            System.out.println("- " + a);
            System.out.println("- " + d);
        } catch (NumberFormatException e) {
            System.out.println("Entrada invalida");
        }
    }

    private void curarTodos() {
        for (Personagem p : personagens) {
            p.curarTotal();
        }
        System.out.println("Todos curados");
    }
}


