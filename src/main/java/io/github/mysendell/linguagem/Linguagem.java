package io.github.mysendell.linguagem;

import io.github.mysendell.interacao.ComandosValidos;
import io.github.mysendell.interacao.Direcoes;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Linguagem {
    private final Map<String, ComandosValidos> comandosMap;
    private final Map<String, Direcoes> direcoesMap;
    // private Map<String, Item> items; // TODO necessario?
    private final Map<String, String> textosMap;
    private static final String DESCONHECIDO = "erro.desconhecido";

    public Linguagem(String codigoLinguagem){
        comandosMap = new HashMap<>(ComandosValidos.values().length);
        direcoesMap = new HashMap<>(Direcoes.values().length);
        textosMap = new HashMap<>(100); // TODO
        textosMap.put("test1", "Marco");
        textosMap.put("test2", "Polo");
        direcoesMap.put("norte", Direcoes.NORTE);
        comandosMap.put("ir", ComandosValidos.IR);
    }

    public @Nullable ComandosValidos getComando(@NonNull String chave){
        return comandosMap.get(tratarChave(chave));
    }

    public @Nullable Direcoes getDirecao(@NonNull String chave){
        return direcoesMap.get(tratarChave(chave));
    }

    public @Nullable String getTexto(@NonNull String chave){
        return textosMap.get(tratarChave(chave));
    }

    public @NonNull String getTextoTratado(@NonNull String chave){
        String resultado = textosMap.get(tratarChave(chave));
        if(resultado == null) {
            resultado = textosMap.get(DESCONHECIDO);
            if (resultado == null)
                resultado = "Error, texto desconhecido!";
        }
        return resultado;
    }

    public @NonNull String getTextoFormatado(@NonNull String texto){
        Pattern pattern = Pattern.compile("!\\{\\w*}!");
        Matcher matcher = pattern.matcher(texto);
        if(!matcher.find())
            return texto;

        StringBuilder resultado = new StringBuilder();
        int ultimoIndex = 0;
        do {
            resultado.append(texto, ultimoIndex, matcher.start());
            String chave = matcher.group();
            chave = chave.substring(2, chave.length() - 2);
            resultado.append(getTextoTratado(chave));
            ultimoIndex = matcher.end();
        }while (matcher.find());

        resultado.append(texto.substring(ultimoIndex));

        return resultado.toString();
    }

    private @NonNull String tratarChave(@NonNull String chave){
        return chave.trim().toLowerCase();
    }
}
