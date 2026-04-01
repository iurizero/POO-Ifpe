package model;

public class InimigoVoador extends Inimigo {

    public InimigoVoador(String nome) {
        super(nome, 70, 15);
    }

    @Override
    public void atacar() {
        System.out.println(nome + " atacou do alto!");
    }
}