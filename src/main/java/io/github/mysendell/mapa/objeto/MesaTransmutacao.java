package io.github.mysendell.mapa.objeto;

import io.github.mysendell.alchemia.CatalisadorAlquemico;
import io.github.mysendell.alchemia.CompostoAlquemico;
import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.InventarioHelper;
import io.github.mysendell.item.InventarioLimitado;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;

public class MesaTransmutacao extends ObjetoInventario{
    private CompostoAlquemico compostoNovo;

    public MesaTransmutacao(String nome, String descricao, String codigo) {
        super(nome, descricao, codigo, new InventarioLimitado(1));
        compostoNovo = null;
    }

    public MesaTransmutacao() {
        super(null, null, null, new InventarioLimitado(1));
        compostoNovo = null;
    }

    @Override
    public @NonNull ResultadoSimples executar(@NonNull Mapa mapa, @NonNull Jogador jogador) {
        ResultadoSimples resultadoOperacao = InventarioHelper.novoItemComposto(inventario, jogador.getMochila(), compostoNovo);
        if(resultadoOperacao.sucediu())
            compostoNovo = null;
        return resultadoOperacao;
    }

    @Override
    public @NonNull ResultadoSimples usarItem(@NonNull Mapa mapa, @NonNull Jogador jogador, @NonNull Item item) {
        CatalisadorAlquemico catalisador = item.getCatalisador();
        if(catalisador == null)
            return new ResultadoSimples("!{resultado.alquimia.catalisador.falta}!", false);
        CompostoAlquemico op1 = catalisador.getCria();
        CompostoAlquemico op2 = catalisador.getRemove();
        if(compostoNovo == null)
            compostoNovo = lerInventario();
        if(op1 == null && op2 == null)
            return new ResultadoSimples("!{resultado.alquimia.catalisador.transmutacao}!", false);

        if(op2 != null) {
            ResultadoSimples resultado = compostoNovo.remover(op2);
            if (!resultado.sucediu())
                return resultado;
        }
        if(op1 != null)
            compostoNovo.adicionar(op1);

        return new ResultadoSimples("!{resultado.alquimia.composto.adicionado}!", true);
    }

    private CompostoAlquemico lerInventario(){
        CompostoAlquemico composto = null;
        for(Item item : inventario.getItens().values()){
            if(composto == null) composto = item.getComposto();
            else composto.adicionar(item.getComposto());
        }
        return composto;
    }
}
