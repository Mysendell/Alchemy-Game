package io.github.mysendell.mapa.objeto;

import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;

public class CaixaPuzzle extends Puzzle{
    private Item recompensa;

    public CaixaPuzzle(String nome, String descricao, String codigo) {
        super(nome, descricao, codigo);
    }

    @Override
    protected ResultadoSimples darRecompensa(@NonNull Mapa mapa, @NonNull Jogador jogador) {
        if(jogador.getMochila().adicionarItem(recompensa))
            return new ResultadoSimples("!{resultado.puzzle.completoLongo}!", true);
        else
            return new ResultadoSimples("!{resultado.inventario.espaco}!", false);
    }

    @Override
    protected ResultadoSimples tirarRecompensa(@NonNull Mapa mapa, @NonNull Jogador jogador) {
        if(jogador.getMochila().removeItem(recompensa))
            return new ResultadoSimples("!{resultado.puzzle.reiniciado}!", true);
        else
            return new ResultadoSimples("!{resultado.inventario.item.inexistente}!", false);
    }
}
