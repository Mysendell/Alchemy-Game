package io.github.mysendell.linguagem;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import io.github.mysendell.interacao.ComandosValidos;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.net.URL;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Representa uma linguagem a ser utilizada no jogo
 * <br>
 * Instancias dessa classe representam uma linguagem specífica e não devem ser armazenadas fora da classe Main
 */
public class Linguagem {
    private final Map<String, ComandosValidos> comandosMap;
    private final Map<String, String> direcoesMap;
    private Map<String, String> itemsMap;
    private Map<String, String> objetosMap;
    private final Map<String, String> textosMap;
    private static final String DESCONHECIDO = "erro.desconhecido";

    private final String comandosKey = "comandos";
    private final String direcoesKey = "direcoes";
    private final String textoKey = "texto";
    private final String itensKey = "itens";
    private final String objetosKey = "objetos";

    private TypeToken<Map<String, ComandosValidos>> comandosMapType = new TypeToken<>() {};
    private TypeToken<Map<String, String>> StringMapType = new TypeToken<>() {};

    /**
     *
     * @param codigoLinguagem o codigo da linguagem a ser lido, ex: pt_br, en_us, es_mx
     * @throws FileNotFoundException caso o {@code codigoLinguagem} seja invalido
     */
    public Linguagem(String codigoLinguagem) throws FileNotFoundException {

        URL nomeArquivo = getClass().getResource("/linguagem/" + codigoLinguagem + ".json");
        if(nomeArquivo == null)
            throw new FileNotFoundException();
        JsonReader reader = new JsonReader(new FileReader(nomeArquivo.getFile()));
        JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();
        Gson gson = new Gson();
        // Lê os mapas do arquivo json
        comandosMap = gson.fromJson(jsonObject.getAsJsonObject(comandosKey), comandosMapType);
        direcoesMap = gson.fromJson(jsonObject.getAsJsonObject(direcoesKey), StringMapType);
        textosMap = gson.fromJson(jsonObject.getAsJsonObject(textoKey), StringMapType);
        itemsMap = gson.fromJson(jsonObject.getAsJsonObject(itensKey), StringMapType);
        objetosMap = gson.fromJson(jsonObject.getAsJsonObject(objetosKey), StringMapType);


        // Adiciona os comandos, direcoes e itens a texto
        for(String chave : comandosMap.keySet()){
            textosMap.put(comandosMap.get(chave).toString(), chave);
        }
        for(String chave : direcoesMap.keySet()){
            textosMap.put(direcoesMap.get(chave), chave);
        }
        for(String chave : itemsMap.keySet()){
            textosMap.put(itemsMap.get(chave), chave);
        }
        for(String chave : objetosMap.keySet()){
            textosMap.put(objetosMap.get(chave), chave);
        }
    }

    /**
     * Mantem o texto original e traduz chaves no formato !{chave}!
     * @param texto o texto a ser formatado
     * @return o texto traduzido
     */
    public @NonNull String getTextoFormatado(@NonNull String texto){
        Pattern pattern = Pattern.compile("!\\{[\\w.]*}!");
        Matcher matcher = pattern.matcher(texto);
        if(!matcher.find()) {
            String resultado = getTexto(texto);
            if(resultado == null)
                return texto;
            return resultado;
        }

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

    /**
     *
     * @param chave o nome do comando a ser traduzido
     * @return o valor de {@code ComandosValidos} equivalente a {@code chave}
     */
    public @Nullable ComandosValidos getComando(@Nullable String chave){
        return comandosMap.get(tratarChave(chave));
    }

    /**
     *
     * @param chave o nome da direcao a ser traduzido
     * @return a direcao equivalente a {@code chave}
     */
    public @Nullable String getDirecao(@Nullable String chave){
        return direcoesMap.get(tratarChave(chave));
    }

    /**
     *
     * @param chave o nome do item a ser traduzido
     * @return o codigo do item
     */
    public @Nullable String getItem(@Nullable String chave){
        return itemsMap.get(tratarChave(chave));
    }

    /**
     *
     * @param chave o nome do objeto a ser traduzido
     * @return o objeto do item
     */
    public @Nullable String getObjeto(@Nullable String chave){
        return objetosMap.get(tratarChave(chave));
    }

    public @Nullable String getEntrada(@Nullable String chave){
        String resultado = getItem(chave);
        if(resultado != null) return resultado;

        resultado = getDirecao(chave);
        if(resultado != null) return resultado;

        resultado = getObjeto(chave);
        if(resultado != null) return resultado;

        ComandosValidos comando = getComando(chave);
        if(comando != null) return comando.toString();

        return null;
    }

    private @Nullable String getTexto(@Nullable String chave){
        return textosMap.get(chave);
    }

    /**
     * Traduz o texto tratando para que o retorno não seja {@code null}
     * @param chave o texto a ser traduzido
     * @return o texto traduzido, ou {@code DESCONHECIDO} caso ele não exista
     */
    public @NonNull String getTextoTratado(@NonNull String chave){
        String resultado = getTexto(chave);
        if(resultado == null) {
            resultado = textosMap.get(DESCONHECIDO);
            if (resultado == null)
                resultado = "Error, texto desconhecido! "  + chave;
            else
                resultado += "| " + chave;
        }
        return resultado;
    }

    private @NonNull String tratarChave(@NonNull String chave){
        return chave.trim().toLowerCase();
    }
}
