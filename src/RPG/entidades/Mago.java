package RPG.entidades;

import RPG.Excessoes.ManaInsuficienteException;
import RPG.Excessoes.PersonagemDerrotadoException;
import RPG.Interfaces.Apresentavel;
import RPG.Interfaces.HabilidadeMagica;

public class Mago extends Personagem implements HabilidadeMagica, Apresentavel {

    private int mana = 100;

    public int getMana () {
        return mana;
    }

    public Mago(String nome, int pontosVida, int poderAtaque, TipoPersonagem tipo, int mana) {

        super(nome, pontosVida, poderAtaque, tipo );
        this.mana = mana;

    }

    @Override
    public void lutar(Personagem adversario) throws PersonagemDerrotadoException {

        if(adversario.getPontosVida() <= 0){
            throw new PersonagemDerrotadoException(
                    adversario.getNome() + " já está derrotado!"
            );
        }

        adversario.receberDano(poderAtaque);

        System.out.println(
                "O Mago " + nome + " golpeou " + adversario.getNome() + " com seu cajado!"
        );

        if(adversario.getPontosVida() <= 0){
            System.out.println(
                    "VITÓRIA! O " + nome + " venceu a luta e derrotou o " + adversario.getNome()
            );
        }
    }

    @Override
    public void apresentar() {
        System.out.println(
                "Eu sou o Mago " + nome + ", mestre das artes arcanas! Mana: " + mana
        );
    }

    @Override
    public void lancarFeitico(Personagem adversario) throws ManaInsuficienteException, PersonagemDerrotadoException {

        if(adversario.getPontosVida() <= 0){
            throw new PersonagemDerrotadoException(
                    adversario.getNome() + " já está derrotado!"
            );
        }

        if (mana < 20) {
            throw new ManaInsuficienteException("Voce nao possui mana o suficiente");
        }

        mana -= 20;

        int danoDevastador = poderAtaque * 3;

        adversario.receberDano(danoDevastador);

        System.out.println(
                nome + " lançou um feitiço causando "
                        + danoDevastador + " de dano!"
        );

        if(adversario.getPontosVida() <= 0){
            System.out.println(
                    "VITÓRIA! O " + nome + " venceu a luta e derrotou o " + adversario.getNome()
            );
        }

    }
}
