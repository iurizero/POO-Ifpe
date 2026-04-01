package model;

public class Boss extends Inimigo {

    public Boss(String nome) {
        super(nome, 200, 25);
    }

    @Override
    public void atacar() {
        System.out.println(nome + " usou ataque devastador!");
    }
}