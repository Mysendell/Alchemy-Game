package io.github.mysendell.mapa;

import io.github.mysendell.alchemia.CompostoAlquemico;
import io.github.mysendell.interacao.Resultado;
import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.Item;
import org.jspecify.annotations.NonNull;

public class PortaSimples implements ILocal{
    private String descricao, chave;
    private Sala saida1, saida2;
    private String saida1Direcao, saida2Direcao;
    private boolean aberta;
    private final String codigo;
    private CompostoAlquemico composto;
    private CompostoAlquemico[] necessarios;

    public PortaSimples(Sala saida1, Sala saida2, String saida1Direcao, String saida2Direcao, String codigo) {
        this.saida1 = saida1;
        this.saida2 = saida2;
        this.saida1Direcao = saida1Direcao;
        this.saida2Direcao = saida2Direcao;
        this.codigo = codigo;
    }

    @Override
    public Resultado<Sala> acharSaida(@NonNull String direcao) {
        if(!aberta){
            return new Resultado<>("!{salas.porta.fechada}!", false, null);
        }
        else if(direcao.equals(saida1Direcao))
            return new Resultado<>("", true, saida1);
        else if(direcao.equals(saida2Direcao))
            return new Resultado<>("", true, saida2);
        return null;
    }

    @Override
    public String descricaoCompleta() {
        return descricao;
    }

    @Override
    public ResultadoSimples usarItem(@NonNull Item item) {
        if(aberta)
            return new ResultadoSimples("!{salas.porta.aberta}!", true);

        if(item.getCodigo().equals(chave) && !aberta){
            aberta = true;
            return new ResultadoSimples("!{salas.porta.aberta}!", true);
        }
        int[] temporario = composto.getElementos().clone();
        composto.adicionar(item.getComposto());
        for(CompostoAlquemico compostoNecessario : necessarios){
            if(!composto.contem(compostoNecessario)) {
                aberta = true;
                return new ResultadoSimples("!{salas.porta.destruida}!", true);
            }
        }

        composto.clear();
        composto.adicionar(temporario);
        return new ResultadoSimples("!{salas.porta.chaveErrada}!", false);
    }

    @Override
    public boolean estaAberta() {
        return aberta;
    }

    public void setAberta(boolean aberta){
        this.aberta = aberta;
    }

    public void mudarAberta(){
        aberta = !aberta;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    public void setTransicoes(String saida1Direcao, Sala saida1, String saida2Direcao, Sala saida2){
        this.saida1Direcao = saida1Direcao;
        this.saida1 = saida1;
        this.saida2Direcao = saida2Direcao;
        this.saida2 = saida2;
    }
}
