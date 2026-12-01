package io.github.mysendell.interacao;


import io.github.mysendell.Main;

import java.util.Scanner;

/**
 * Implementa {@code ITerminal} usando o terminal base do sistema operacional
 * @see ITerminal
 */
public class Terminal implements ITerminal{
    private final Scanner scanner;

    public Terminal() {
        scanner = new Scanner(System.in);
        Main.iniciarContexto("pt_br", "mapaBase", "itensBase", "objetosBase", "alquimiaBase");
    }

    public void imprimirTexto(String texto){
        System.out.println(texto);
    }

    public String lerEntrada() {
        return scanner.nextLine();
    }

    @Override
    public void iniciarJogo() {
    }

    @Override
    public void reiniciar() {

    }

    @Override
    public void fechar() {
        Main.sair();
    }

    @Override
    public void limpar() {
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }
}