package io.github.mysendell.mapa;

import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.Map;

public class Mapa {
    private final Map<String, ILocal> locais = new HashMap<>();
    private ILocal inicio;

    public Mapa(){
        inicializarMapa();
    }

    private void inicializarMapa(){ // TODO possivel json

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
