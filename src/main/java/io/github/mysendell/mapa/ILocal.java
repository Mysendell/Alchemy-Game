package io.github.mysendell.mapa;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public interface ILocal {
    ILocal getSaida(@Nullable String direcao);
    void adicionarSaida(@NonNull String direcao, @Nullable ILocal sala);
    boolean estaAberta();
    String getDescricao();
    String getCodigo();
}
