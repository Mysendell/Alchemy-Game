package io.github.mysendell;

import com.google.gson.stream.JsonReader;
import org.jspecify.annotations.Nullable;

import java.io.*;
import java.net.URISyntaxException;

public class ArquivoHelper {
    public static Reader lerArquivo(String pasta, String arquivo) throws FileNotFoundException, URISyntaxException {
        InputStream arquivoJar = ArquivoHelper.class.getResourceAsStream(pasta+arquivo);
        if(arquivoJar == null) {
            String caminho = ArquivoHelper.class.getProtectionDomain().getCodeSource().getLocation().toURI()
                    .resolve(arquivo).getPath();
            if(caminho == null)
                throw new FileNotFoundException();
            else
                return new FileReader(caminho);
        }
        else
            return new InputStreamReader(arquivoJar);
    }

    public static JsonReader lerJson(String pasta, String arquivo) throws IOException {
        Reader reader;
        try {
            reader = lerArquivo(pasta, arquivo);
        } catch (URISyntaxException e) {
            throw new IOException(e);
        }
        return new JsonReader(reader);
    }
}
