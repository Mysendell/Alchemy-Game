package io.github.mysendell.linguagem;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import io.github.mysendell.interacao.ComandosValidos;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static io.github.mysendell.Main.basePath;

public class Linguagem {
    private final Map<String, ComandosValidos> comandosMap;
    private final Map<String, String> direcoesMap;
    // private Map<String, Item> items; // TODO necessario?
    private final Map<String, String> textosMap;
    private static final String DESCONHECIDO = "erro.desconhecido";

    private final String comandosKey = "comandos";
    private final String direcoesKey = "direcoes";
    private final String textoKey = "texto";

    private TypeToken<Map<String, ComandosValidos>> comandosMapType = new TypeToken<>() {};
    private TypeToken<Map<String, String>> direcoesMapType = new TypeToken<>() {};
    private TypeToken<Map<String, String>> textosMapType = new TypeToken<>() {};

    public Linguagem(String codigoLinguagem) throws FileNotFoundException {
        JsonReader reader = null;
        reader = new JsonReader(new FileReader(basePath.resolve( "linguagem/"+codigoLinguagem + ".json").toString()));
        JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();
        Gson gson = new Gson();
        comandosMap = gson.fromJson(jsonObject.getAsJsonObject(comandosKey), comandosMapType);
        direcoesMap = gson.fromJson(jsonObject.getAsJsonObject(direcoesKey), direcoesMapType);
        textosMap = gson.fromJson(jsonObject.getAsJsonObject(textoKey), textosMapType);

        for(String chave : comandosMap.keySet()){
            textosMap.put(comandosMap.get(chave).toString(), chave);
        }
        for(String chave : direcoesMap.keySet()){
            textosMap.put(direcoesMap.get(chave), chave);
        }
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

    public @Nullable ComandosValidos getComando(@NonNull String chave){
        return comandosMap.get(tratarChave(chave));
    }

    public @Nullable String getDirecao(@NonNull String chave){
        return direcoesMap.get(tratarChave(chave));
    }

    public @Nullable String getTexto(@NonNull String chave){
        return textosMap.get(tratarChave(chave));
    }

    public @NonNull String getTextoTratado(@NonNull String chave){
        String resultado = getTexto(tratarChave(chave));
        if(resultado == null) {
            resultado = textosMap.get(DESCONHECIDO);
            if (resultado == null)
                resultado = "Error, texto desconhecido!";
        }
        return resultado;
    }

    private @NonNull String tratarChave(@NonNull String chave){
        return chave.trim().toLowerCase();
    }
}
