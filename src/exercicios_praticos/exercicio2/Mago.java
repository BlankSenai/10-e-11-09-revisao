package exercicios_praticos.exercicio2;

public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome, 90, 28, 6);
    }

    @Override
    protected int incrementoVidaPorNivel() { return 10; }

    @Override
    protected int incrementoAtaquePorNivel() { return 6; }

    @Override
    protected int incrementoDefesaPorNivel() { return 2; }

    @Override
    public int calcularAtaqueEfetivo() {
        return (int) Math.round(getAtaque() * 1.20); // mago tem alto dano
    }

    @Override
    public int calcularDefesaEfetiva() {
        return getDefesa();
    }
}


