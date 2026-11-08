package io.github.mysendell.interacao;

import io.github.mysendell.Main;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.ILocal;

public enum ComandosValidos {
    IR((parametros) -> {
        parametros = parametros.trim().toUpperCase(); // TODO trad

        Jogador jogador = Main.getJogador();
        ILocal novoLocal = jogador.getLocalAtual().getSaida(parametros);

        if(novoLocal == null)
            return new Resultado("Saida não existe", false, false);
        if(!novoLocal.estaAberta())
            return new Resultado("Saida não esta aberta", false, false);

        Main.getMapa().moverJogador(jogador, novoLocal);

        return new Resultado("Movido com sucesso", false, true);
    }),

    OBSERVAR((parametros) -> {
        return new Resultado(Main.getJogador().getLocalAtual().getDescricao(), false, true);
    });

    private final ComandoFuncao funcao;

    ComandosValidos(ComandoFuncao funcao){
        this.funcao = funcao;
    }

    public Resultado executar(String parametros){
        return funcao.executar(parametros);
    }
}
