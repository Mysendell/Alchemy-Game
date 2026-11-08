package io.github.mysendell.mapa;

import io.github.mysendell.jogador.Jogador;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.Map;

import static io.github.mysendell.interacao.Direcoes.*;

public class Mapa {
    private final Map<String, ILocal> locais = new HashMap<>();
    private ILocal inicio;

    public Mapa(){
        inicializarMapa();
    }

    private void inicializarMapa(){ // TODO possivel json
        Sala salaA = new Sala("SalaA", "Esta sala contém um A", "SalaA");
        Sala salaB = new Sala("SalaB", "Esta sala contém um B", "SalaB");

        salaA.adicionarSaida(NORTE.toString(), salaB);
        salaB.adicionarSaida(SUL.toString(), salaA);

        adicionarLocal(salaA);
        adicionarLocal(salaB);
        inicio = salaA;
    }

    public void moverJogador(Jogador jogador, ILocal local){
        jogador.setLocalAtual(local);
    }

    public void adicionarLocal(@NonNull ILocal local){
        locais.put(local.getCodigo(), local);
    }

    public void removerLocal(@NonNull ILocal local){
        locais.remove(local.getCodigo());
    }

    public ILocal getLocal(@NonNull String codigo){
        return locais.get(codigo);
    }

    public ILocal getInicio() {
        return inicio;
    }
}
