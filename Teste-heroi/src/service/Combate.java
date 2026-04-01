package service;

import model.Heroi;
import model.Inimigo;

public class Combate {

    public static void lutar(Heroi heroi, Inimigo inimigo) {

        System.out.println("\n⚔️ Batalha começou contra: " + inimigo.getNome());

        int turno = 1;

        while (inimigo.estaVivo()) {

            System.out.println("\n--- Turno " + turno + " ---");

            // Herói ataca
            heroi.atacar(inimigo);
            System.out.println("Vida do inimigo: " + inimigo.getVida());

            if (!inimigo.estaVivo()) {
                break;
            }

            // Inimigo ataca
            inimigo.atacar();

            turno++;
        }

        System.out.println("\n🏆 " + inimigo.getNome() + " foi derrotado!");
    }
}