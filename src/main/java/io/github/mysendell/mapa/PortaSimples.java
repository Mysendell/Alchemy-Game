package io.github.mysendell.mapa;

import io.github.mysendell.interacao.Resultado;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class PortaSimples implements ILocal{
    private String descricao;
    private Sala saida1, saida2;
    private String saida1Direcao, saida2Direcao;
    private boolean aberta;
    private final String codigo;

    public PortaSimples(Sala saida1, Sala saida2, String saida1Direcao, String saida2Direcao, String codigo) {
        this.saida1 = saida1;
        this.saida2 = saida2;
        this.saida1Direcao = saida1Direcao;
        this.saida2Direcao = saida2Direcao;
        this.codigo = codigo;
    }

    @Override
    public Resultado<Sala> getSaida(@NonNull String direcao) {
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
        return "DESCRICAO AQUI PORTA PORTA";
    }

    @Override
    public boolean estaAberta() {
        return aberta;
    }

    public void setAberta(boolean aberta){
        this.aberta = aberta;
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

    public void setSaida1(Sala saida1) {
        this.saida1 = saida1;
    }

    public void setSaida2(Sala saida2) {
        this.saida2 = saida2;
    }

    public void setSaida1Direcao(String saida1Direcao) {
        this.saida1Direcao = saida1Direcao;
    }

    public void setSaida2Direcao(String saida2Direcao) {
        this.saida2Direcao = saida2Direcao;
    }
}
