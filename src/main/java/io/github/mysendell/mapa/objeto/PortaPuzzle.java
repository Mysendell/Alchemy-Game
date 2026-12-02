package io.github.mysendell.mapa.objeto;

import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import io.github.mysendell.mapa.PortaSimples;
import org.jspecify.annotations.NonNull;

public class PortaPuzzle extends Puzzle{
    private PortaSimples porta;

    public PortaPuzzle(String nome, String descricao, String codigo) {
        super(nome, descricao, codigo);
    }

    @Override
    protected ResultadoSimples darRecompensa(@NonNull Mapa mapa, @NonNull Jogador jogador) {
        porta.setAberta(true);
        return new ResultadoSimples("!{resultado.puzzle.completoLongo}!", true);
    }

    @Override
    protected ResultadoSimples tirarRecompensa(@NonNull Mapa mapa, @NonNull Jogador jogador) {
        porta.setAberta(false);
        return new ResultadoSimples("!{resultado.puzzle.reiniciado}!", true);
    }
}
