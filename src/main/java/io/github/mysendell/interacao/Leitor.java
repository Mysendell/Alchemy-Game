package io.github.mysendell.interacao;

public class Leitor {
    private final ITerminal terminal;

    public Leitor(ITerminal terminal){
        this.terminal = terminal;
    }

    public Comando proximoComando(){
        String[] entrada = terminal.lerEntrada().trim().toUpperCase().split("\\s+", 2);

        return new Comando(ComandosValidos.valueOf(entrada[0]), entrada[1]);
    }
}
