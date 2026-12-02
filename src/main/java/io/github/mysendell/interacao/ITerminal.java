package io.github.mysendell.interacao;

/**
 * Representa a tela a ser usada pelo usuario,
 * qualquer classe que implementar esta interface é uma tela válida para o jogo
 */
public interface ITerminal {
    void imprimirTexto(String texto);
    String lerEntrada();
    void iniciarJogo();
    void reiniciar();
    void fechar();
    void limpar();
}
