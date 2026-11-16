package io.github.mysendell.mapa;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Representa um local, seja um sala, corredor, porta
 * <br>
 * Todo local tem que possuir ao menos uma saida, descricao e codigo, podendo tambem estar fechada ou aberta
 */
public interface ILocal {
    ILocal getSaida(@Nullable String direcao);
    void adicionarSaida(@NonNull String direcao, @Nullable ILocal sala);
    boolean estaAberta();
    String getDescricao();
    String getCodigo();
    String descricaoCompleta();
    String getNome();
}
