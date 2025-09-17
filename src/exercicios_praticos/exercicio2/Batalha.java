package exercicios_praticos.exercicio2;

import java.util.Random;

public class Batalha {
    private static final Random RNG = new Random();

    public static ResultadoBatalha lutar(Personagem a, Personagem b) {
        a.curarTotal();
        b.curarTotal();

        StringBuilder log = new StringBuilder();
        int turno = 1;
        while (a.estaVivo() && b.estaVivo() && turno <= 50) { // limite de turnos
            executarTurno(a, b, log, turno);
            if (!b.estaVivo()) break;
            executarTurno(b, a, log, turno);
            turno++;
        }

        Personagem vencedor = a.estaVivo() ? a : b;
        Personagem perdedor = a.estaVivo() ? b : a;

        int xpGanha = calcularExperiencia(perdedor, vencedor);
        vencedor.ganharExperiencia(xpGanha);

        return new ResultadoBatalha(vencedor, perdedor, xpGanha, log.toString());
    }

    private static void executarTurno(Personagem atacante, Personagem defensor, StringBuilder log, int turno) {
        int ataque = atacante.calcularAtaqueEfetivo();
        int defesa = defensor.calcularDefesaEfetiva();

        // variação aleatória leve (±10%)
        double variacao = 0.9 + RNG.nextDouble() * 0.2;
        int danoBruto = (int) Math.round(ataque * variacao);
        int dano = Math.max(0, danoBruto - defesa);

        defensor.receberDano(dano);

        log.append("Turno ").append(turno)
           .append(" | ").append(atacante.getNome())
           .append(" causa ").append(dano)
           .append(" em ").append(defensor.getNome())
           .append(" (vida ").append(defensor.getVidaAtual()).append("/"
                   + defensor.getVidaMaxima()).append(")\n");
    }

    private static int calcularExperiencia(Personagem perdedor, Personagem vencedor) {
        int base = 80;
        int bonusNivel = Math.max(0, perdedor.getNivel() - vencedor.getNivel()) * 20;
        return base + bonusNivel;
    }

    public static class ResultadoBatalha {
        public final Personagem vencedor;
        public final Personagem perdedor;
        public final int experienciaGanha;
        public final String log;

        public ResultadoBatalha(Personagem vencedor, Personagem perdedor, int experienciaGanha, String log) {
            this.vencedor = vencedor;
            this.perdedor = perdedor;
            this.experienciaGanha = experienciaGanha;
            this.log = log;
        }
    }
}


