package io.github.mysendell;

import io.github.mysendell.alchemia.AlchemiaControlador;
import io.github.mysendell.interacao.*;
import io.github.mysendell.item.ItemControlador;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.linguagem.Linguagem;
import io.github.mysendell.mapa.InvalidMapException;
import io.github.mysendell.mapa.Mapa;
import javafx.application.Platform;
import org.jspecify.annotations.NonNull;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;

public class Main {
    private static ITerminal terminal;
    private static Leitor leitor;
    private static Mapa mapa;
    private static ItemControlador itemControlador;
    private static AlchemiaControlador alchemiaControlador;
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

        //terminal.imprimirTexto("Bem Vindo!\n");
        terminal.imprimirTexto(linguagem.getTextoFormatado(jogador.getLocalAtual().descricaoCompleta())+"\n");
        boolean saindo = false;

        while(!saindo) {
            try {
                Comando comando = leitor.proximoComando(linguagem);
                saindo = processarComando(comando);
            } catch(IllegalArgumentException e) {
                terminal.imprimirTexto(e.getMessage()+"\n");
            }
        }
    }

    private static boolean processarComando(Comando comando){
        ResultadoSimples resultado = comando.executar(jogador, mapa);
        terminal.imprimirTexto(linguagem.getTextoFormatado(resultado.getMensagem()) + "\n");
        return false;
    }

    public static void iniciarContexto(@NonNull String linguagemCodigo, @NonNull String mapaCodigo,
                                       @NonNull String itensCodigo, @NonNull String objetosCodigo,
                                       @NonNull String alchemiaCodigo){
        try {
            linguagem = new Linguagem(linguagemCodigo);
        } catch (IOException e) {
            terminal.imprimirTexto("Linguagem nao encontrada");
            return; // Todo tratar esse erro
        }

        try {
            itemControlador = new ItemControlador(itensCodigo);
        } catch (IOException e) {
            terminal.imprimirTexto("Itens nao encontrados");
            return;
        }

        try {
            alchemiaControlador = new AlchemiaControlador(alchemiaCodigo);
        } catch (IOException e) {
            terminal.imprimirTexto("Alchemia nao encontrada");
            return;
        }

        try {
            mapa = new Mapa(mapaCodigo, objetosCodigo, itemControlador);
        } catch (IOException e) {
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

    public static AlchemiaControlador getAlchemiaControlador() {
        return alchemiaControlador;
    }

    public static ItemControlador getItemControlador() {
        return itemControlador;
    }
}
