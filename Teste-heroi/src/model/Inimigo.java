package model;

public abstract class Inimigo  {
    protected String nome;
    protected int vida;
    protected int dano;

    public Inimigo(String nome, int vida, int dano) {
        this.nome = nome;
        this.vida = vida;
        this.dano = dano;
    }

    public void receberDano(int dano) {
        this.vida -= dano;
        if (this.vida < 0) this.vida = 0;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public abstract void atacar(); //// cada inimigo implementa diferente

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }
}
