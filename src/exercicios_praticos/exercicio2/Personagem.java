package exercicios_praticos.exercicio2;

public abstract class Personagem {
    private final String nome;
    private int vidaMaxima;
    private int vidaAtual;
    private int ataqueBase;
    private int defesaBase;

    private int nivel;
    private int experiencia;

    public Personagem(String nome, int vida, int ataque, int defesa) {
        this.nome = nome;
        this.vidaMaxima = vida;
        this.vidaAtual = vida;
        this.ataqueBase = ataque;
        this.defesaBase = defesa;
        this.nivel = 1;
        this.experiencia = 0;
    }

    public String getNome() { return nome; }
    public int getVidaAtual() { return vidaAtual; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getAtaque() { return ataqueBase; }
    public int getDefesa() { return defesaBase; }
    public int getNivel() { return nivel; }
    public int getExperiencia() { return experiencia; }

    public boolean estaVivo() { return vidaAtual > 0; }

    public void receberDano(int dano) {
        vidaAtual = Math.max(0, vidaAtual - dano);
    }

    public void curarTotal() { vidaAtual = vidaMaxima; }

    public void ganharExperiencia(int qtd) {
        if (qtd <= 0) return;
        experiencia += qtd;
        while (experiencia >= experienciaParaProximoNivel()) {
            experiencia -= experienciaParaProximoNivel();
            subirNivel();
        }
    }

    protected int experienciaParaProximoNivel() {
        return 100 + (nivel - 1) * 50; // 100, 150, 200, ...
    }

    protected void subirNivel() {
        nivel++;
        int vidaGanha = incrementoVidaPorNivel();
        int ataqueGanho = incrementoAtaquePorNivel();
        int defesaGanha = incrementoDefesaPorNivel();

        vidaMaxima += vidaGanha;
        ataqueBase += ataqueGanho;
        defesaBase += defesaGanha;
        curarTotal();
    }

    // Incrementos específicos por classe
    protected abstract int incrementoVidaPorNivel();
    protected abstract int incrementoAtaquePorNivel();
    protected abstract int incrementoDefesaPorNivel();

    // Modificadores de classe no ataque/defesa efetivos
    public int calcularAtaqueEfetivo() { return getAtaque(); }
    public int calcularDefesaEfetiva() { return getDefesa(); }

    @Override
    public String toString() {
        return nome + " [Nv " + nivel + "] Vida: " + vidaAtual + "/" + vidaMaxima +
                " Atk: " + ataqueBase + " Def: " + defesaBase + " XP: " + experiencia + "/" + experienciaParaProximoNivel();
    }
}


