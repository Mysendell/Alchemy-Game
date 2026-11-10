package io.github.mysendell;

import io.github.mysendell.interacao.*;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.linguagem.Linguagem;
import io.github.mysendell.mapa.Mapa;

public class Main {
    private static ITerminal terminal;
    private static Leitor leitor;
    private static Mapa mapa;
    private static Jogador jogador;
    private static Linguagem linguagem;
    private static final double PESO_MAXIMO = 50.0;

    public static void main(String[] args) {
        terminal = Terminal.getInstance();
        leitor = new Leitor(terminal);
        linguagem = new Linguagem("pt_br");
        mapa = new Mapa();
        jogador = new Jogador(PESO_MAXIMO);
        jogador.setLocalAtual(mapa.getInicio());

        terminal.imprimirTexto("Bem Vindo!\n");
        boolean saindo = false;
        terminal.imprimirTexto(linguagem.getTextoFormatado("Texto Formatado 123 '!{test1}!' voce ouviu isso?? '!{test2}!'\n"));
        terminal.imprimirTexto(linguagem.getTextoFormatado("!{test1}!\n"));

        while(!saindo) {
            terminal.imprimirTexto("> ");
            Comando comando = leitor.proximoComando(linguagem);
            Resultado resultado = processarComando(comando);
            saindo = resultado.estaSaindo();
            terminal.imprimirTexto(linguagem.getTexto(resultado.getMensagem()) + "\n");

        }
    }

    private static Resultado processarComando(Comando comando){
        return comando.executar();
    }

    public static Jogador getJogador(){
        return jogador;
    }

    public static Mapa getMapa() {
        return mapa;
    }

    public static Linguagem getLinguagem() {
        return linguagem;
    }
}
