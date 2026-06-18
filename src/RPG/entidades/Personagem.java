package RPG.entidades;

import RPG.Excessoes.PersonagemDerrotadoException;

public abstract class Personagem {
    protected int pontosVida;
    protected int poderAtaque;
    protected  TipoPersonagem tipo;
    private static int totalPersonagens = 0;
    protected String nome;

    public int getPontosVida() {
        return pontosVida;
    }

    public int getPoderAtaque() {
        return poderAtaque;
    }

    public TipoPersonagem getTipo() {
        return tipo;
    }

    public void setTipo(TipoPersonagem tipo) {
        this.tipo = tipo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public static int getTotalPersonagens() {
        return totalPersonagens;
    }

    public Personagem(String nome, int pontosVida, int poderAtaque, TipoPersonagem tipo) {
        this.nome = nome;
        this.pontosVida = pontosVida;
        this.poderAtaque = poderAtaque;
        this.tipo = tipo;

        totalPersonagens++;
    }

    public abstract void lutar(Personagem adversario) throws PersonagemDerrotadoException;

    public void receberDano(int dano) throws PersonagemDerrotadoException {

        if (pontosVida <= 0) {
            throw new PersonagemDerrotadoException("Voce foi derrotado");
        }

        pontosVida -= dano;
    }

    public void receberDano(int dano, boolean defesaAtiva) throws PersonagemDerrotadoException {

        if (pontosVida <= 0) {
            throw new PersonagemDerrotadoException("Voce nao possui vida");
        }
        if (!defesaAtiva) {
            pontosVida -= dano;
        }  else {
            pontosVida -= dano / 2;
        }
    }

    public final void exibirStatus() {
        System.out.println(
                "\n=== STATUS ===" +
                        "\nNome: " + nome +
                        "\nVida: " + pontosVida +
                        "\nClasse: " + tipo +
                        "\nDano: " + poderAtaque
        );
    }
}
