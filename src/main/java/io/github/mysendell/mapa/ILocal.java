package io.github.mysendell.mapa;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public interface ILocal {
    ILocal getSaida(@Nullable String direcao);
    boolean estaAberta();
    String getDescricao();
    String getCodigo();
}
