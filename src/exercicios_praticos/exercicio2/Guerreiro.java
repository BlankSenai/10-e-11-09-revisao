package exercicios_praticos.exercicio2;

public class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome, 140, 18, 12);
    }

    @Override
    protected int incrementoVidaPorNivel() { return 20; }

    @Override
    protected int incrementoAtaquePorNivel() { return 4; }

    @Override
    protected int incrementoDefesaPorNivel() { return 3; }

    @Override
    public int calcularAtaqueEfetivo() {
        return (int) Math.round(getAtaque() * 1.10); // guerreiro bate 10% mais
    }

    @Override
    public int calcularDefesaEfetiva() {
        return (int) Math.round(getDefesa() * 1.10); // e defende 10% mais
    }
}


