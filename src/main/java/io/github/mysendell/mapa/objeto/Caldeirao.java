package io.github.mysendell.mapa.objeto;

import io.github.mysendell.Main;
import io.github.mysendell.alchemia.CatalisadorAlquemico;
import io.github.mysendell.alchemia.CompostoAlquemico;
import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.InventarioCaldeirao;
import io.github.mysendell.item.InventarioHelper;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class Caldeirao extends ObjetoInventario{
    CompostoAlquemico resultado, dissolvido, solido;

    public Caldeirao(String nome, String descricao, String codigo) {
        super(nome, descricao, codigo, new InventarioCaldeirao());
        resultado = Main.getAlquimiaControlador().getComposto("composto.vazio").clone();
        dissolvido = resultado.clone();
        solido = resultado.clone();
    }

    public Caldeirao() {
        super(null, null, null, new InventarioCaldeirao());
        resultado = Main.getAlquimiaControlador().getComposto("composto.vazio").clone();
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
        CatalisadorAlquemico catalisador = item.getCatalisador();
        if(catalisador == null)
            return new ResultadoSimples("!{resultado.alquimia.catalisador.falta}!", false);

        CompostoAlquemico solidoCopia = solido.clone();
        CompostoAlquemico dissolvidoCopia = dissolvido.clone();
        CompostoAlquemico resultadoCopia = resultado.clone();

        ResultadoSimples resultadoOperacao;
        resultadoOperacao = realizarOperacao(catalisador.getSepara(), solidoCopia, dissolvidoCopia);
        if(!resultadoOperacao.sucediu()) return resultadoOperacao;

        resultadoOperacao = realizarOperacao(catalisador.getJunta(), dissolvidoCopia, resultadoCopia);
        if(!resultadoOperacao.sucediu()) return resultadoOperacao;

        realizarOperacao(catalisador.getRemove(), solidoCopia, null);
        if(!resultadoOperacao.sucediu()){
            realizarOperacao(catalisador.getRemove(), dissolvidoCopia, null);
            if(!resultadoOperacao.sucediu())
                return resultadoOperacao;
        }

        solido = solidoCopia;
        dissolvido = dissolvidoCopia;
        resultado = resultadoCopia;

        if(catalisador.getCria() != null)
            resultado.adicionar(catalisador.getCria());

        return new ResultadoSimples("!{resultado.alquimia.composto.adicionado}!", true);
    }

    private ResultadoSimples realizarOperacao(@Nullable CompostoAlquemico operacao, CompostoAlquemico doador, @Nullable CompostoAlquemico receptor){
        if(operacao == null)
            return new ResultadoSimples(null, true);
        ResultadoSimples resultadoOperacao = doador.remover(operacao);
        if(!resultadoOperacao.sucediu())
            return resultadoOperacao;

        if(receptor != null)
            receptor.adicionar(operacao);
        return new ResultadoSimples("!{resultado.alquimia.composto.adicionado}!", true);
    }

    private void atualizarSolido(){
        for(Item item : ((InventarioCaldeirao) inventario).getItensNovos())
            solido.adicionar(item.getComposto());
    }

    @Override
    public String descricaoLonga(){
        StringBuilder desc = new StringBuilder(super.descricaoLonga());
        if(resultado.magnitude() > 0)
            desc.append("\n!{caldeirao.resultado}!: ").append(resultado);
        if(dissolvido.magnitude() > 0)
            desc.append("\n!{caldeirao.dissolvido}!: ").append(dissolvido);
        if(solido.magnitude() > 0)
            desc.append("\n!{caldeirao.solido}!: ").append(solido);

        return desc.toString();
    }
}
