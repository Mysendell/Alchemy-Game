package io.github.mysendell.mapa.objeto;

import io.github.mysendell.Main;
import io.github.mysendell.alchemia.CatalizadorAlchemico;
import io.github.mysendell.alchemia.CompostoAlchemico;
import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.InventarioCaulderao;
import io.github.mysendell.item.InventarioHelper;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class Caldeirao extends ObjetoInventario{
    CompostoAlchemico resultado, dissolvido, solido;

    public Caldeirao(String nome, String descricao, String codigo) {
        super(nome, descricao, codigo, new InventarioCaulderao());
    }

    @Override
    public @NonNull ResultadoSimples executar(@NonNull Mapa mapa, @NonNull Jogador jogador) {
        ResultadoSimples resultadoOperacao = InventarioHelper.novoItemComposto(inventario, jogador.getMochila(), resultado);
        if(resultadoOperacao.sucediu()) {
            resultado.clear();
            dissolvido.clear();
            solido.clear();
        }
        return resultadoOperacao;
    }

    @Override
    public @NonNull ResultadoSimples usarItem(@NonNull Mapa mapa, @NonNull Jogador jogador, @NonNull Item item) {
        atualizarSolido();
        String catalizadorNome = item.getCatalizador();
        CatalizadorAlchemico catalizador = Main.getAlchemiaControlador().getCatalizador(catalizadorNome);
        if(catalizador == null)
            return new ResultadoSimples("!{resultado.alchemia.catalizador.falta}!", false);

        ResultadoSimples resultadoOperacao;
        resultadoOperacao = realizarOperacao(catalizador.getSepara(), solido, dissolvido);
        if(!resultadoOperacao.sucediu()) return resultadoOperacao;

        resultadoOperacao = realizarOperacao(catalizador.getJunta(), dissolvido, resultado);
        if(!resultadoOperacao.sucediu()) return resultadoOperacao;

        if(catalizador.getCria() != null)
            resultado.adicionar(catalizador.getCria());

        realizarOperacao(catalizador.getSepara(), solido, null);
        if(!resultadoOperacao.sucediu()){
            realizarOperacao(catalizador.getSepara(), dissolvido, null);
            if(!resultadoOperacao.sucediu())
                return resultadoOperacao;
        }

        return new ResultadoSimples("!{resultado.alchemia.compost.adicionado}!", true);
    }

    private ResultadoSimples realizarOperacao(@Nullable CompostoAlchemico operacao, CompostoAlchemico doador, @Nullable CompostoAlchemico receptor){
        if(operacao == null)
            return new ResultadoSimples(null, true);
        ResultadoSimples resultadoOperacao = doador.remover(operacao);
        if(!resultadoOperacao.sucediu())
            return resultadoOperacao;

        if(receptor != null)
            receptor.adicionar(operacao);
        return new ResultadoSimples("!{resultado.alchemia.compost.adicionado}!", true);
    }

    private void realizarOperacao(@Nullable CompostoAlchemico operacao, CompostoAlchemico receptor){

    }

    private void atualizarSolido(){
        for(Item item : ((InventarioCaulderao) inventario).getItensNovos())
            solido.adicionar(item.getComposto());
    }
}
