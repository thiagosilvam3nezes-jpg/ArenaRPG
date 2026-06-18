package RPG.Interfaces;

import RPG.Excessoes.ManaInsuficienteException;
import RPG.Excessoes.PersonagemDerrotadoException;
import RPG.entidades.Personagem;

public interface HabilidadeMagica {
    void lancarFeitico(Personagem adversario) throws ManaInsuficienteException, PersonagemDerrotadoException;
}
