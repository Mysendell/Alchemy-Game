package io.github.mysendell.interacao;

import io.github.mysendell.linguagem.Linguagem;
import org.jspecify.annotations.NonNull;

public class Leitor {
    private final ITerminal terminal;

    public Leitor(ITerminal terminal){
        this.terminal = terminal;
    }

    public Comando proximoComando(@NonNull Linguagem linguagem){
        String[] entrada = terminal.lerEntrada().split("\\s+", 2);
        ComandosValidos comando = linguagem.getComando(entrada[0]);
        if(comando == null)
            throw new IllegalArgumentException("error.invalidCommand"); //TODO error melhor
        String parametros = entrada.length > 1 ? entrada[1] : null;
        if(parametros != null)
            parametros = parametros.trim().toLowerCase();
        return new Comando(comando, parametros);
    }
}
