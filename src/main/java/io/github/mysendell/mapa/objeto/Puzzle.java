package io.github.mysendell.mapa.objeto;

import io.github.mysendell.alchemia.CompostoAlquemico;
import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;

public abstract class Puzzle extends Objeto{
    private CompostoAlquemico inicial;
    protected CompostoAlquemico atual;
    private CompostoAlquemico[] alvos;
    private double pureza;
    private int usos;
    private int usosAtual;
    private boolean completado = false;

    public Puzzle(String nome, String descricao, String codigo) {
        super(nome, descricao, codigo);
    }

    protected abstract ResultadoSimples darRecompensa(@NonNull Mapa mapa, @NonNull Jogador jogador);
    protected abstract ResultadoSimples tirarRecompensa(@NonNull Mapa mapa, @NonNull Jogador jogador);

    protected ResultadoSimples reset(@NonNull Mapa mapa, @NonNull Jogador jogador){
        usosAtual = usos;
        atual = inicial.clone();
        if(completado){
            ResultadoSimples resultadoSimples = tirarRecompensa(mapa, jogador);
            if(resultadoSimples.sucediu())
                completado = false;
            else
                return resultadoSimples;
        }
        return new ResultadoSimples("!{resultado.puzzle.reiniciado}!", true);
    }

    public boolean completo(){
        for(CompostoAlquemico alvo : alvos){
            if(atual.contem(alvo)){
                double variacao = (double) alvo.magnitude() / atual.magnitude();
                if(pureza <= variacao)
                    return true;
            }
        }
        return false;
    }

    @Override
    public String descricaoLonga(){
        if(atual == null) {
            atual = inicial.clone();
            usosAtual = usos;
        }
        StringBuilder desc = new StringBuilder(super.descricaoLonga());
        desc.append("\n!{puzzle.atual}!: ").append(atual);
        desc.append("\n!{puzzle.alvo}!: ");
        for(CompostoAlquemico composto : alvos)
            desc.append("\n\t").append(composto);
        desc.append("\n!{puzzle.pureza}!: ").append(pureza);
        if(completado)
            desc.append(" | !{resultado.puzzle.completo}!");
        else
            desc.append(" | !{resultado.puzzle.naoCompleto}!");
        return desc.toString();
    }

    @Override
    public @NonNull ResultadoSimples executar(@NonNull Mapa mapa, @NonNull Jogador jogador) {
        return reset(mapa, jogador);
    }

    @Override
    public @NonNull ResultadoSimples usarItem(@NonNull Mapa mapa, @NonNull Jogador jogador, @NonNull Item item){
        if(atual == null) {
            atual = inicial.clone();
            usosAtual = usos;
        }
        if(completado)
            return new ResultadoSimples("!{resultado.puzzle.completo}!", false);
        if(usosAtual > 0) {
            if(item.getComposto() == null)
                return new ResultadoSimples("resultado.alquimia.composto.falta", false);
            usosAtual--;
            atual.adicionar(item.getComposto());
        }
        else
            return new ResultadoSimples("!{resultado.puzzle.tentativasExcedidas}!", false);
        if(completo()) {
            completado = true;
            return darRecompensa(mapa, jogador);
        }
        else
            return new ResultadoSimples("!{resultado.puzzle.adicionado}!", true);
    }
}
