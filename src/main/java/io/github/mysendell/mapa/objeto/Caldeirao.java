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
        resultado = Main.getAlchemiaControlador().getComposto("composto.vazio").clone();
        dissolvido = resultado.clone();
        solido = resultado.clone();
    }

    public Caldeirao() {
        super(null, null, null, new InventarioCaulderao());
        resultado = Main.getAlchemiaControlador().getComposto("composto.vazio").clone();
        dissolvido = resultado.clone();
        solido = resultado.clone();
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

        CompostoAlchemico solidoCopia = solido.clone();
        CompostoAlchemico dissolvidoCopia = dissolvido.clone();
        CompostoAlchemico resultadoCopia = resultado.clone();

        ResultadoSimples resultadoOperacao;
        resultadoOperacao = realizarOperacao(catalizador.getSepara(), solidoCopia, dissolvidoCopia);
        if(!resultadoOperacao.sucediu()) return resultadoOperacao;

        resultadoOperacao = realizarOperacao(catalizador.getJunta(), dissolvidoCopia, resultadoCopia);
        if(!resultadoOperacao.sucediu()) return resultadoOperacao;

        realizarOperacao(catalizador.getRemove(), solidoCopia, null);
        if(!resultadoOperacao.sucediu()){
            realizarOperacao(catalizador.getRemove(), dissolvidoCopia, null);
            if(!resultadoOperacao.sucediu())
                return resultadoOperacao;
        }

        solido = solidoCopia;
        dissolvido = dissolvidoCopia;
        resultado = resultadoCopia;

        if(catalizador.getCria() != null)
            resultado.adicionar(catalizador.getCria());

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

    private void atualizarSolido(){
        for(Item item : ((InventarioCaulderao) inventario).getItensNovos())
            solido.adicionar(item.getComposto());
    }

    @Override
    public String descricaoLonga(){
        StringBuilder desc = new StringBuilder(super.descricaoLonga());
        if(resultado.magnitude() > 0)
            desc.append("\n").append(resultado);
        if(dissolvido.magnitude() > 0)
            desc.append("\n").append(dissolvido);
        if(solido.magnitude() > 0)
            desc.append("\n").append(solido);

        return desc.toString();
    }
}
