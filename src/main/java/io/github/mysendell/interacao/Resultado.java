package io.github.mysendell.interacao;

/**
 * Representa o resultado de uma operacao
 * @see Comando
 */
public class Resultado<T> {
    /**
     * A mensagem retornada pela operacao
     */
    private final String mensagem;
    /**
     * Boolean representando se a operacao foi um sucesso
     */
    private final boolean sucesso;
    /**
     * Valor representado o retorno da operacao
    */
    private final T valor;

    public Resultado(String mensagem, boolean sucesso, T valor) {
        this.mensagem = mensagem;
        this.sucesso = sucesso;
        this.valor = valor;
    }

    public Resultado(String mensagem, boolean sucesso) {
        this.mensagem = mensagem;
        this.sucesso = sucesso;
        this.valor = null;
    }

    public String getMensagem() {
        return mensagem;
    }

    public boolean sucediu() {
        return sucesso;
    }

    public T getValor() {
        return valor;
    }
}

