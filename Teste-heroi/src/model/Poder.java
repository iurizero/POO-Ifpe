package model;

public class Poder {
    private String nome;
    private int dano;

    public Poder(String nome, int dano) {
        this.nome = nome;
        this.dano = dano;
    }

    public void usar(Inimigo inimigo) {
        inimigo.receberDano(dano);
        System.out.println("Usou poder " + nome);
    }
}
