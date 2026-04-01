package model;

public class InimigoComum extends Inimigo {

    public InimigoComum(String nome) {
        super(nome, 50, 10);
    }

    @Override
    public void atacar() {
        System.out.println(nome + " atacou com golpe básico!");
    }
}
