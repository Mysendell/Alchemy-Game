package io.github.mysendell.mapa.objeto;

import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;

public class Placa extends Objeto{
    public Placa(String nome, String descricao, String codigo) {
        super(nome, descricao, codigo);
    }

    @Override
    public String descricaoLonga(){
        return "!{objetos.placa}!:\n" + super.descricaoLonga();
    }

    @Override
    public @NonNull ResultadoSimples executar(@NonNull Mapa mapa, @NonNull Jogador jogador) {
        return new ResultadoSimples(descricaoLonga(), true);
    }

    @Override
    public @NonNull ResultadoSimples usarItem(@NonNull Mapa mapa, @NonNull Jogador jogador, @NonNull Item item) {
        return new ResultadoSimples(descricaoLonga(), true);
    }
}
