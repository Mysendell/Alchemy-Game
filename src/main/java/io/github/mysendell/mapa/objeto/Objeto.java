package io.github.mysendell.mapa.objeto;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.reflect.TypeToken;
import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

@JsonAdapter(Objeto.ObjetoDeserializer.class)
public abstract class Objeto {
    private String nome, descricao;
    private final String codigo;
    private final List<String> requerimentos;

    protected static TypeToken<List<String>> requerimentosType = new TypeToken<>() {};

    public Objeto(String nome, String descricao, String codigo) {
        this.nome = nome;
        this.descricao = descricao;
        this.codigo = codigo;
        requerimentos = new ArrayList<>();
    }

    public List<String> getRequerimentos() {
        return requerimentos;
    }

    abstract public @NonNull ResultadoSimples executar(@NonNull Mapa mapa, @NonNull Jogador jogador);

    abstract public @NonNull ResultadoSimples usarItem(@NonNull Mapa mapa, @NonNull Jogador jogador, @NonNull Item item);

    public String descricaoLonga(){
        return "[!{"+codigo+"}!] !{"+ nome + "}!:\n!{" + descricao + "}!";
    }

    public String getDescricao() {
        return descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public static class ObjetoDeserializer implements JsonDeserializer<Objeto> {
        @Override
        public Objeto deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            JsonObject jsonObject = json.getAsJsonObject();
            switch (jsonObject.get("tipo").getAsString()) {
                case "alavanca" -> {
                    return context.deserialize(jsonObject, Alavanca.class);
                }
                case "caldeirao" -> {
                    return context.deserialize(jsonObject, Caldeirao.class);
                }
                case "mesaTransmutacao" -> {
                    return context.deserialize(jsonObject, MesaTransmutacao.class);
                }
                case "ItemPuzzle" -> {
                    return context.deserialize(jsonObject, ItemPuzzle.class);
                }
                case "PortaPuzzle" -> {
                    return context.deserialize(jsonObject, PortaPuzzle.class);
                }
                case "TestePuzzle" -> {
                    return context.deserialize(jsonObject, TestePuzzle.class);
                }
                case "Placa" -> {
                    return context.deserialize(jsonObject, Placa.class);
                }
            }
            return null;
        }
    }
}
