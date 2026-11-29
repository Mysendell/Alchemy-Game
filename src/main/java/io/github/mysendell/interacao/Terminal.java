package io.github.mysendell.interacao;


import java.util.Scanner;

/**
 * Implementa {@code ITerminal} usando o terminal base do sistema operacional
 * @see ITerminal
 */
public class Terminal implements ITerminal{
    private final Scanner scanner;

    public Terminal() {
        scanner = new Scanner(System.in);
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

    }

    @Override
    public void limpar() {
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }
}