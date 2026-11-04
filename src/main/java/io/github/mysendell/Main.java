package io.github.mysendell;

import io.github.mysendell.interacao.Comando;
import io.github.mysendell.interacao.ITerminal;
import io.github.mysendell.interacao.Leitor;
import io.github.mysendell.interacao.Terminal;

public class Main {
    private static ITerminal terminal;
    private static Leitor leitor;
    public static void main(String[] args) {
        terminal = Terminal.getInstance();
        leitor = new Leitor(terminal);
        terminal.imprimirTexto("Bem Vindo!\n");
        boolean saindo = false;

        while(!saindo) {
            terminal.imprimirTexto(">");
            Comando comando = leitor.proximoComando();
            saindo = processarComando(comando);

        }
    }

    private static boolean processarComando(Comando comando){
        boolean saindo = false;
        switch (comando.getComandoPrincipal()){
            case IR -> {
                ir(comando);
            }
        }
        return saindo;
    }

    private static void ir(Comando comando) {
        terminal.imprimirTexto(comando.getComandoPrincipal().toString()+"\n");
        terminal.imprimirTexto(comando.getParametros()+"\n");
    }
}
