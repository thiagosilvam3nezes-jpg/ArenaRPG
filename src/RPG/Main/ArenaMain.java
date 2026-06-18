package RPG.Main;

import java.util.ArrayList;

import RPG.Excessoes.ManaInsuficienteException;
import RPG.Excessoes.PersonagemDerrotadoException;
import RPG.entidades.*;

public class ArenaMain {

    public static void main(String[] args) {

        Guerreiro guerreiro =
                new Guerreiro(
                        "Arthur",
                        120,
                        20,
                        TipoPersonagem.GUERREIRO,
                        15
                );

        Mago mago =
                new Mago(
                        "Merlin",
                        100,
                        15,
                        TipoPersonagem.MAGO,
                        100
                );

        Chefao chefao =
                new Chefao(
                        "Rei Anao",
                        200,
                        25,
                        TipoPersonagem.CHEFAO
                );

        chefao.setFuria(true);

        System.out.println(
                "Total de personagens criados: "
                        + Personagem.getTotalPersonagens()
        );

        guerreiro.apresentar();
        mago.apresentar();
        chefao.apresentar();

        ArrayList<Personagem> arena = new ArrayList<>();

        arena.add(guerreiro);
        arena.add(mago);
        arena.add(chefao);

        System.out.println("\n=== STATUS INICIAL ===");

        for (Personagem p : arena) {
            p.exibirStatus();
        }

        try {

            System.out.println("\n=== COMBATE ===");

            guerreiro.lutar(mago);

            mago.lutar(guerreiro);

            mago.lancarFeitico(chefao);

            chefao.lutar(guerreiro);

            System.out.println("\n=== DEFESA ATIVA ===");

            guerreiro.receberDano(40, true);

            guerreiro.exibirStatus();

            System.out.println("\n=== GASTANDO TODA A MANA ===");

            while (true) {
                mago.lancarFeitico(chefao);
            }

        } catch (ManaInsuficienteException e) {

            System.out.println(
                    "ERRO DE MANA: "
                            + e.getMessage()
            );

        } catch (PersonagemDerrotadoException e) {

            System.out.println(
                    "ERRO DE COMBATE: "
                            + e.getMessage()
            );
        }

        try {

            System.out.println(
                    "\n=== TESTE DE PERSONAGEM DERROTADO ==="
            );

            guerreiro.lutar(chefao);

        } catch (PersonagemDerrotadoException e) {

            System.out.println(
                    "ERRO: "
                            + e.getMessage()
            );
        }
    }
}