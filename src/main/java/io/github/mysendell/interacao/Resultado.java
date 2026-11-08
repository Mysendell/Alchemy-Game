package io.github.mysendell.interacao;

public class Resultado {
    private final String mensagem; // TODO trad
    private final boolean saindo, sucesso;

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

    public boolean sucediu() { // TODO rename this
        return sucesso;
    }
}
