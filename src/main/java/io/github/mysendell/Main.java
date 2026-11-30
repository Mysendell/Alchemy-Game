package io.github.mysendell;

import io.github.mysendell.interacao.*;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.linguagem.Linguagem;
import io.github.mysendell.mapa.Mapa;

import java.io.FileNotFoundException;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public class Main {
    public static final Path basePath = FileSystems.getDefault().getPath("src/main/resources").toAbsolutePath();
    private static ITerminal terminal;
    private static Leitor leitor;
    private static Mapa mapa;
    private static Jogador jogador;
    private static Linguagem linguagem;
    private static final double PESO_MAXIMO = 50.0;

    public static void main(String[] args) {
        terminal = Terminal.getInstance();
        leitor = new Leitor(terminal);
        try {
            linguagem = new Linguagem("pt_br");
        } catch (FileNotFoundException e) {
            terminal.imprimirTexto("Linguagem nao encontrada");
            return; // Todo tratar esse erro
        }

        try {
            mapa = new Mapa("mapaBase");
        } catch (FileNotFoundException e) {
            terminal.imprimirTexto("Mapa nao encontrada");
            return; // Todo tratar esse erro
        }
        jogador = new Jogador(PESO_MAXIMO);
        jogador.setLocalAtual(mapa.getInicio());

        terminal.imprimirTexto("Bem Vindo!\n");
        boolean saindo = false;
        terminal.imprimirTexto(linguagem.getTextoFormatado("Texto Formatado 123 '!{misc.teste1}!' voce ouviu isso?? '!{misc.teste2}!'\n"));
        terminal.imprimirTexto(linguagem.getTextoFormatado("!{misc.teste1}!\n"));

        while(!saindo) {
            terminal.imprimirTexto("> ");

            try {
                Comando comando = leitor.proximoComando(linguagem);
                Resultado resultado = processarComando(comando);
                saindo = resultado.estaSaindo();
                terminal.imprimirTexto(linguagem.getTextoTratado(resultado.getMensagem()) + "\n");
            } catch (IllegalArgumentException e){
                terminal.imprimirTexto("Error, Comando inválido!\n");
            }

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
