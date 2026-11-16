package io.github.mysendell.interacao;


import java.util.Scanner;

/**
 * Implementa {@code ITerminal} usando o terminal base do sistema operacional
 * @see ITerminal
 */
public class Terminal implements ITerminal{
    private static Terminal terminal;
    private final Scanner scanner;

    private Terminal() {
        scanner = new Scanner(System.in);
    }

    public static Terminal getInstance(){
        if(terminal == null)
            terminal = new Terminal();
        return terminal;
    }

    public void imprimirTexto(String texto){
        System.out.print(texto);
    }

    public String lerEntrada() {
        return scanner.nextLine();
    }
}