package io.github.mysendell.mapa;

import io.github.mysendell.interacao.Resultado;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Representa um local, seja um sala, corredor, porta
 * <br>
 * Todo local tem que possuir ao menos uma saida, descricao e codigo, podendo tambem estar fechada ou aberta
 */
public interface ILocal {
    Resultado<Sala> getSaida(@NonNull String direcao);
    boolean estaAberta();
    String getCodigo();
    String descricaoCompleta();
}
