package io.github.mysendell;

import io.github.mysendell.interacao.Comando;
import io.github.mysendell.interacao.ITerminal;
import io.github.mysendell.interacao.Leitor;
import io.github.mysendell.interacao.Terminal;
import io.github.mysendell.item.Inventario;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;

public class Main {
    private static ITerminal terminal;
    private static Leitor leitor;
    private static Mapa mapa;
    private static Jogador jogador;
    private static final double PESO_MAXIMO = 50.0;

    public static void main(String[] args) {
        terminal = Terminal.getInstance();
        leitor = new Leitor(terminal);
        mapa = new Mapa();
        jogador = new Jogador(PESO_MAXIMO);
        jogador.setLocalAtual(mapa.getInicio());

        terminal.imprimirTexto("Bem Vindo!\n");
        boolean saindo = false;

        while(!saindo) {
            terminal.imprimirTexto(">");
            Comando comando = leitor.proximoComando();
            saindo = processarComando(comando);
        }
    }

    private static boolean processarComando(Comando comando){
        return comando.executar();
    }

    private static void ir(Comando comando) {
        terminal.imprimirTexto(comando.getComandoPrincipal().toString()+"\n");
        terminal.imprimirTexto(comando.getParametros()+"\n");
    }
}
