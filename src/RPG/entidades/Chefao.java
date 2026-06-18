package RPG.entidades;

import RPG.Excessoes.PersonagemDerrotadoException;
import RPG.Interfaces.Apresentavel;

public final class Chefao extends Personagem implements Apresentavel {
    private boolean furia;

    public Chefao(String nome, int pontosVida, int poderAtaque, TipoPersonagem tipo) {
        super(nome, pontosVida, poderAtaque, tipo);
    }

    public boolean isFuria() {
        return furia;
    }

    public void setFuria(boolean furia) {
        this.furia = furia;
    }

    @Override
    public void lutar(Personagem adversario) throws PersonagemDerrotadoException {

        if(getPontosVida() <= 0) {
            throw new PersonagemDerrotadoException(getNome() + " foi derrotado!"
            );
        }

        if(adversario.getPontosVida() <= 0){
            throw new PersonagemDerrotadoException(
                    adversario.getNome() + " já foi derrotado!"
            );
        }

        int dano = poderAtaque;

        if(furia){
            dano *= 2;
        }

        adversario.receberDano(dano);

        System.out.println(
                "O Chefão " + nome + " esmagou " + adversario.getNome() + " causando " + dano + " de dano!"
        );

        if(adversario.getPontosVida() <= 0){
            System.out.println("VITÓRIA! O " + nome + " venceu a luta e derrotou o " + adversario.getNome() + "!"
            );
        }
    }

    @Override
    public void apresentar() {
        System.out.println("Eu sou o Chefão " + nome + ", o terror da arena!"
        );
    }
}
