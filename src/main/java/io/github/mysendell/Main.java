package io.github.mysendell;

import io.github.mysendell.interacao.*;
import io.github.mysendell.item.ItemControlador;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.linguagem.Linguagem;
import io.github.mysendell.mapa.InvalidMapException;
import io.github.mysendell.mapa.Mapa;
import javafx.application.Platform;
import org.jspecify.annotations.Nullable;

import java.io.FileNotFoundException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.concurrent.CountDownLatch;

public class Main {
    private static ITerminal terminal;
    private static Leitor leitor;
    private static Mapa mapa;
    private static ItemControlador itemControlador;
    private static Jogador jogador;
    private static Linguagem linguagem;
    private static final double PESO_MAXIMO = 50.0;
    private static CountDownLatch latchInicio = new CountDownLatch(1);

    public static void main(String[] args) throws InterruptedException {
        terminal = new Janela();

        latchInicio.await();
        Platform.runLater(() -> terminal.iniciarJogo());
        leitor = new Leitor(terminal);
        jogador = new Jogador(PESO_MAXIMO);
        jogador.setLocalAtual(mapa.getInicio());

        terminal.imprimirTexto("Bem Vindo!");
        terminal.imprimirTexto(linguagem.getTextoFormatado(jogador.getLocalAtual().descricaoCompleta())+"\n");
        boolean saindo = false;

        while(!saindo) {
            try {
                Comando comando = leitor.proximoComando(linguagem);
                saindo = processarComando(comando);
            } catch(IllegalArgumentException e) {
                terminal.imprimirTexto(e.getLocalizedMessage());
            }
        }
    }

    private static boolean processarComando(Comando comando){
        Resultado resultado = comando.executar(jogador, mapa);
        terminal.imprimirTexto(linguagem.getTextoFormatado(resultado.getMensagem()) + "\n");
        return false;
    }

    public static void iniciarContexto(@Nullable String linguagemCodigo, @Nullable String mapaCodigo,
                                       @Nullable String itensCodigo, @Nullable String objetosCodigo){
        try {
            linguagem = new Linguagem(linguagemCodigo);
        } catch (FileNotFoundException e) {
            terminal.imprimirTexto("Linguagem nao encontrada");
            return; // Todo tratar esse erro
        }

        try {
            itemControlador = new ItemControlador(itensCodigo);
        } catch (FileNotFoundException e) {
            terminal.imprimirTexto("Itens nao encontrados");
            return;
        }

        try {
            mapa = new Mapa(mapaCodigo, objetosCodigo, itemControlador);
        } catch (FileNotFoundException e) {
            terminal.imprimirTexto("Mapa nao encontrada");
            return;
        } catch (InvalidMapException e) {
            terminal.imprimirTexto(e.getMessage());
            return;
        }
        latchInicio.countDown();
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
