package io.github.mysendell.mapa.objeto;

import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;

public class TestePuzzle extends Puzzle{
    public TestePuzzle(String nome, String descricao, String codigo) {
        super(nome, descricao, codigo);
    }

    @Override
    protected ResultadoSimples darRecompensa(@NonNull Mapa mapa, @NonNull Jogador jogador) {
        return new ResultadoSimples("!{resultado.teste.completoLongo}!", true);
    }

    @Override
    protected ResultadoSimples tirarRecompensa(@NonNull Mapa mapa, @NonNull Jogador jogador) {
        return new ResultadoSimples("!{resultado.puzzle.reiniciando}!", true);
    }
}
