package RPG.entidades;

import RPG.Excessoes.PersonagemDerrotadoException;
import RPG.Interfaces.Apresentavel;

public class Guerreiro extends Personagem implements Apresentavel {
    private int forcaFisica;


    public Guerreiro( String nome, int pontosVida, int poderAtaque, TipoPersonagem tipo, int forcaFisica) {
        super( nome, pontosVida, poderAtaque, tipo );
        this.forcaFisica = forcaFisica;
    }

    @Override
    public void lutar(Personagem adversario) throws PersonagemDerrotadoException {

        if(adversario.getPontosVida() <= 0){
            throw new PersonagemDerrotadoException(
                    adversario.getNome() + " já foi derrotado!"
            );
        }

        if(getPontosVida() <= 0){
            throw new PersonagemDerrotadoException(
                    getNome() + " já foi derrotado!"
            );
        }

        int dano = getPoderAtaque() + forcaFisica;

        adversario.receberDano(dano);

        System.out.println(
                "O Guerreiro " + nome + " atacou " + adversario.getNome() + " com sua espada!"
        );

        if(adversario.getPontosVida() <= 0){

            System.out.println(
                    "VITÓRIA! O " + nome + " venceu a luta e derrotou o " + adversario.getNome() + "!"
            );

        }

        System.out.println(
                "O Guerreiro " + nome + " atacou " + adversario.getNome() + " com sua espada!"
        );

    }

    @Override
    public void apresentar() {
        System.out.println("Eu sou o Guerreiro " + nome + ", mestre da espada!"
        );
    }
}
