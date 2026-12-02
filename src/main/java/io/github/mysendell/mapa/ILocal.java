package io.github.mysendell.mapa;

import io.github.mysendell.interacao.Resultado;
import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.Item;
import org.jspecify.annotations.NonNull;

/**
 * Representa um local, seja um sala, corredor, porta
 * <br>
 * Todo local tem que possuir ao menos uma saida, descricao e codigo, podendo tambem estar fechada ou aberta
 */
public interface ILocal {
    Resultado<Sala> acharSaida(@NonNull String direcao);
    boolean estaAberta();
    String getCodigo();
    String descricaoCompleta();
    ResultadoSimples usarItem(@NonNull Item item);
}
