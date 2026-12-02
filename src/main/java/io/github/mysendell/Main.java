package io.github.mysendell;

import io.github.mysendell.alchemia.AlquimiaControlador;
import io.github.mysendell.interacao.*;
import io.github.mysendell.item.ItemControlador;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.linguagem.Linguagem;
import io.github.mysendell.mapa.InvalidMapException;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;

public class Main {
    private static ITerminal terminal;
    private static Leitor leitor;
    private static Mapa mapa;
    private static ItemControlador itemControlador;
    private static AlquimiaControlador alquimiaControlador;
    private static Jogador jogador;
    private static Linguagem linguagem;
    private static final double PESO_MAXIMO = 50.0;
    private static CountDownLatch latchInicio = new CountDownLatch(1);
    private static boolean saindo = false;
    private static boolean menu = true;

    public static void main(String[] args) throws InterruptedException {
        terminal = new Terminal();
        while(menu){
            fluxoJogo();
            latchInicio = new CountDownLatch(1);
            terminal.reiniciar();
        }
        terminal.fechar();
    }

    private static void fluxoJogo() throws InterruptedException {
        latchInicio.await();
        menu = false;
        terminal.iniciarJogo();
        leitor = new Leitor(terminal);
        jogador = new Jogador(PESO_MAXIMO);
        jogador.setLocalAtual(mapa.getInicio());

        //terminal.imprimirTexto("Bem Vindo!\n");
        terminal.imprimirTexto(linguagem.getTextoFormatado(jogador.getLocalAtual().descricaoCompleta())+"\n");


        while(!saindo && !menu) {
            try {
                Comando comando = leitor.proximoComando(linguagem);
                processarComando(comando);
            } catch(IllegalArgumentException e) {
                terminal.imprimirTexto(linguagem.getTextoFormatado("!{"+e.getMessage()+"}!\n"));
            }
        }
    }

    private static void processarComando(Comando comando){
        ResultadoSimples resultado = comando.executar(jogador, mapa);
        terminal.imprimirTexto(linguagem.getTextoFormatado(resultado.getMensagem()) + "\n");
    }

    public static void sair(){
        saindo = true;
    }

    public static void irMenu(){
        menu = true;
    }

    public static void limpar(){
        terminal.limpar();
    }

    public static void iniciarContexto(@NonNull String linguagemCodigo, @NonNull String mapaCodigo,
                                       @NonNull String itensCodigo, @NonNull String objetosCodigo,
                                       @NonNull String alquimiaCodigo){
        try {
            linguagem = new Linguagem(linguagemCodigo);
        } catch (IOException e) {
            terminal.imprimirTexto("Linguagem nao encontrada");
            return; // Todo tratar esse erro
        }

        try {
            alquimiaControlador = new AlquimiaControlador(alquimiaCodigo);
        } catch (IOException e) {
            terminal.imprimirTexto(linguagem.getTextoFormatado("erro.alquimia"));
            return;
        }

        try {
            itemControlador = new ItemControlador(itensCodigo);
        } catch (IOException e) {
            terminal.imprimirTexto(linguagem.getTextoFormatado("erro.item"));
            return;
        }

        try {
            mapa = new Mapa();
            mapa.inicializarMapa(mapaCodigo, objetosCodigo, itemControlador);
        } catch (IOException e) {
            terminal.imprimirTexto(linguagem.getTextoFormatado("erro.mapa"));
            return;
        } catch (InvalidMapException e) {
            terminal.imprimirTexto(linguagem.getTextoFormatado(e.getMessage()));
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

    public static AlquimiaControlador getAlquimiaControlador() {
        return alquimiaControlador;
    }

    public static ItemControlador getItemControlador() {
        return itemControlador;
    }
}
