package io.github.mysendell.interacao;


import java.util.Scanner;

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

    @Override
    public String lerEntrada() {
        return scanner.nextLine();
    }
}