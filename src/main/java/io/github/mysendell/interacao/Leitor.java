package io.github.mysendell.interacao;

import io.github.mysendell.linguagem.Linguagem;
import org.jspecify.annotations.NonNull;

/**
 * Lê e trata as entradas do usuário
 */
public class Leitor {
    private final ITerminal terminal;

    public Leitor(ITerminal terminal){
        this.terminal = terminal;
    }

    /**
     * Lê proxima linha e a separa em duas partes usando um espaço como separador,
     * a primeira parte é o {@code Comando} a ser executado, a segunda os {@code parametros}
     * @param linguagem a linguagem sendo usada pelo usário, usada para ler o {@code Comando}
     * @return O {@code Comando} lido
     * @throws IllegalArgumentException caso o {@code Comando} lido seja inválido
     * @see Comando
     */
    public Comando proximoComando(@NonNull Linguagem linguagem) throws IllegalArgumentException{
        String entrada = terminal.lerEntrada();
        terminal.imprimirTexto(entrada);
        String[] entradaSeparada = entrada.split("\\s+", 2);
        ComandosValidos comando = linguagem.getComando(entradaSeparada[0]);

        if(comando == null)
            throw new IllegalArgumentException("error.invalidCommand"); //TODO error melhor

        String parametros = entradaSeparada.length > 1 ? entradaSeparada[1] : null;
        if(parametros != null)
            parametros = parametros.trim().toLowerCase();

        return new Comando(comando, parametros);
    }
}
