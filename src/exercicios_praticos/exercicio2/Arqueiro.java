package exercicios_praticos.exercicio2;

public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome, 110, 22, 8);
    }

    @Override
    protected int incrementoVidaPorNivel() { return 12; }

    @Override
    protected int incrementoAtaquePorNivel() { return 5; }

    @Override
    protected int incrementoDefesaPorNivel() { return 2; }

    @Override
    public int calcularAtaqueEfetivo() {
        return (int) Math.round(getAtaque() * 1.15); // arqueiro critico consistente
    }

    @Override
    public int calcularDefesaEfetiva() {
        return (int) Math.round(getDefesa() * 1.05);
    }
}


