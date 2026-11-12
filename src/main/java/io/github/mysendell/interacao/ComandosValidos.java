package io.github.mysendell.interacao;

import com.google.gson.annotations.SerializedName;
import io.github.mysendell.Main;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.ILocal;

public enum ComandosValidos {
    @SerializedName("comando.ir")
    IR((parametros) -> {
        String direcao = Main.getLinguagem().getDirecao(parametros);

        Jogador jogador = Main.getJogador();
        ILocal novoLocal = jogador.getLocalAtual().getSaida(direcao);

        if(novoLocal == null)
            return new Resultado("Saida não existe", false, false);
        if(!novoLocal.estaAberta())
            return new Resultado("Saida não esta aberta", false, false);

        Main.getMapa().moverJogador(jogador, novoLocal);

        return new Resultado("Movido com sucesso", false, true);
    }),

    OBSERVAR((parametros) -> new Resultado(Main.getJogador().getLocalAtual().getDescricao(), false, true));

    private final ComandoFuncao funcao;

    ComandosValidos(ComandoFuncao funcao){
        this.funcao = funcao;
    }

    public Resultado executar(String parametros){
        return funcao.executar(parametros);
    }
}
