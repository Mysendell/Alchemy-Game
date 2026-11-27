package io.github.mysendell.mapa.objeto;

import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import io.github.mysendell.mapa.PortaSimples;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class Alavanca extends Objeto{
    private String sucesso, falha, abre;

    public Alavanca(String nome, String descricao, String codigo) {
        super(nome, descricao, codigo);
    }

    @Override
    public @NonNull ResultadoSimples executar(@NonNull Mapa mapa, @NonNull Jogador jogador){
        boolean temRequerimento = false;
        for(String itemCodigo : super.getRequerimentos())
            if(jogador.getMochila().possueItem(itemCodigo))
                temRequerimento = true;
        if(!temRequerimento) return new ResultadoSimples(falha, false);
        if(!abre.isEmpty()){
            if(mapa.getLocal(abre) instanceof PortaSimples portaSimples)
                portaSimples.mudarAberta();
        }
        return new ResultadoSimples(sucesso, true);
    }

    @Override
    public @NonNull ResultadoSimples usarItem(@NonNull Mapa mapa, @NonNull Jogador jogador, @Nullable Item item) {
        return executar(mapa, jogador);
    }
}
