package br.com.formulariojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/** Reads and writes form records in a UTF-8 JSON file. */
public class RepositorioRegistros {

    private static final Type TIPO_LISTA =
            new TypeToken<List<RegistroFormulario>>() { }.getType();

    private final Path arquivo;
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public RepositorioRegistros(Path arquivo) {
        this.arquivo = arquivo;
    }

    public Path getArquivo() {
        return arquivo;
    }

    public void adicionar(RegistroFormulario registro) throws IOException {
        List<RegistroFormulario> registros = listar();
        registros.add(registro);
        salvar(registros);
    }

    public List<RegistroFormulario> listar() throws IOException {
        if (!Files.exists(arquivo)) {
            return new ArrayList<>();
        }

        try (Reader reader = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            List<RegistroFormulario> registros = gson.fromJson(reader, TIPO_LISTA);
            return registros == null ? new ArrayList<>() : registros;
        } catch (JsonParseException ex) {
            throw new IOException("O arquivo JSON contém dados inválidos: " + arquivo, ex);
        }
    }

    private void salvar(List<RegistroFormulario> registros) throws IOException {
        Path destino = arquivo.toAbsolutePath();
        Path pasta = destino.getParent();
        Files.createDirectories(pasta);
        Path temporario = Files.createTempFile(pasta, "formulario-", ".tmp");

        try {
            try (Writer writer = Files.newBufferedWriter(temporario, StandardCharsets.UTF_8)) {
                gson.toJson(registros, writer);
            }

            try {
                Files.move(temporario, destino,
                        StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(temporario, destino, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporario);
        }
    }
}
