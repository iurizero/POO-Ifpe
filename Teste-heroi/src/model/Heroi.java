package model;

import java.util.ArrayList;
import java.util.List;

public class Heroi {
    private String nome;
    private int vida;
    private int dano;
    private List<Poder> poderes;

    public Heroi(String nome) {
        this.nome = nome;
        this.vida = 100;
        this.dano = 20;
        this.poderes = new ArrayList<>();
    }

    public void adicionarPoder(Poder poder) {
        poderes.add(poder);
    }

    public void atacar(Inimigo inimigo) {
        inimigo.receberDano(dano);
        System.out.println(nome + " atacou " + inimigo.nome);
    }

    public void usarPoder(int index, Inimigo inimigo) {
        if (index < poderes.size()) {
            poderes.get(index).usar(inimigo);
        }
    }
}
