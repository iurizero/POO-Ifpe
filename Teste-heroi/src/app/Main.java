package app;

import model.*;
import service.Combate;

public class Main {

    public static void main(String[] args) {

        // Criando herói
        Heroi heroi = new Heroi("Iuri");

        // Criando poderes
        Poder fogo = new Poder("Bola de Fogo", 30);
        Poder gelo = new Poder("Rajada de Gelo", 20);

        // Adicionando poderes ao herói
        heroi.adicionarPoder(fogo);
        heroi.adicionarPoder(gelo);

        // Criando inimigos
        Inimigo inimigo1 = new InimigoComum("Goblin");
        Inimigo inimigo2 = new InimigoVoador("Morcego Gigante");
        Inimigo boss = new Boss("Dragão");

        // Testando ataques simples
        System.out.println("=== Teste de ataque básico ===");
        heroi.atacar(inimigo1);

        System.out.println("\n=== Teste de poder ===");
        heroi.usarPoder(0, inimigo1); // Bola de fogo

        // Testando combate completo
        System.out.println("\n=== Combate contra inimigo comum ===");
        Combate.lutar(heroi, inimigo1);

        System.out.println("\n=== Combate contra inimigo voador ===");
        Combate.lutar(heroi, inimigo2);

        System.out.println("\n=== Combate contra BOSS ===");
        Combate.lutar(heroi, boss);

        System.out.println("\n=== Fim do jogo ===");
    }
}
