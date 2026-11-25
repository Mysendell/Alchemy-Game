package io.github.mysendell;

import io.github.mysendell.interacao.*;
import io.github.mysendell.item.ItemControlador;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.linguagem.Linguagem;
import io.github.mysendell.mapa.InvalidMapException;
import io.github.mysendell.mapa.Mapa;
import javafx.application.Platform;

import java.io.FileNotFoundException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.concurrent.CountDownLatch;

public class Main {
    public static final Path basePath = FileSystems.getDefault().getPath("src/main/resources").toAbsolutePath();
    private static ITerminal terminal;
    private static Leitor leitor;
    private static Mapa mapa;
    private static ItemControlador itemControlador;
    private static Jogador jogador;
    private static Linguagem linguagem;
    private static final double PESO_MAXIMO = 50.0;

    public static void main(String[] args) throws InterruptedException {
        terminal = new Janela();

        leitor = new Leitor(terminal);
        try {
            linguagem = new Linguagem("pt_br");
        } catch (FileNotFoundException e) {
            terminal.imprimirTexto("Linguagem nao encontrada");
            return; // Todo tratar esse erro
        }

        try {
            itemControlador = new ItemControlador("itensBase");
        } catch (FileNotFoundException e) {
            terminal.imprimirTexto("Itens nao encontrados");
            return;
        }

        try {
            mapa = new Mapa("mapaBase", itemControlador);
        } catch (FileNotFoundException | InvalidMapException e) {
            terminal.imprimirTexto("Mapa nao encontrada");
            return;
        }
        jogador = new Jogador(PESO_MAXIMO);
        jogador.setLocalAtual(mapa.getInicio());

        terminal.imprimirTexto("Bem Vindo!");
        terminal.imprimirTexto(linguagem.getTextoFormatado(jogador.getLocalAtual().descricaoCompleta())+"\n");
        boolean saindo = false;

        while(!saindo) {
            Comando comando = leitor.proximoComando(linguagem);
            saindo = processarComando(comando);
        }
    }

    private static boolean processarComando(Comando comando){
        Resultado resultado = comando.executar(jogador, mapa);
        terminal.imprimirTexto(linguagem.getTextoFormatado(resultado.getMensagem()) + "\n");
        return false;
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
