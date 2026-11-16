package io.github.mysendell.interacao;

/**
 * Representa o resultado de um comando
 * @see Comando
 */
public class Resultado {
    /**
     * A mensagem retornada pelo comando
     */
    private final String mensagem;
    /**
     * Boolean representando se o usuário deseja sair do jogo
     */
    private final boolean saindo;
    /**
     * Boolean representando se o comando foi um sucesso
     */
    private final boolean sucesso;

    public Resultado(String mensagem, boolean saindo, boolean sucesso) {
        this.mensagem = mensagem;
        this.saindo = saindo;
        this.sucesso = sucesso;
    }

    public String getMensagem() {
        return mensagem;
    }

    public boolean estaSaindo() {
        return saindo;
    }

    public boolean sucediu() {
        return sucesso;
    }
}
