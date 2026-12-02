package io.github.mysendell.interacao;

public class ResultadoSimples extends Resultado<Void> {
    public ResultadoSimples(String mensagem, boolean sucesso) {
        super(mensagem, sucesso);
    }
}
