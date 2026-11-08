package io.github.mysendell.mapa;

import org.jspecify.annotations.NonNull;

public interface ILocal {
    ILocal getSaida(@NonNull String direcao);
    boolean estaAberta();
    String getDescricao(); // TODO trad
    String getCodigo();
}
