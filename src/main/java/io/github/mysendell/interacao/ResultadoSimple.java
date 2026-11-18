package io.github.mysendell.interacao;

public class ResultadoSimple extends Resultado<Void> {
    public ResultadoSimple(String mensagem, boolean sucesso) {
        super(mensagem, sucesso);
    }
}
