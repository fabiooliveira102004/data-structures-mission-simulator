package ToCruz.Logs;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.IOException;

public class JsonExporter {
    public static void exportLogToJson(Object log, String filePath) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String jsonOutput = gson.toJson(log);

        // Exibir no console
        System.out.println(jsonOutput);

        // Salvar em um arquivo
        try (FileWriter fileWriter = new FileWriter(filePath)) {
            fileWriter.write(jsonOutput);
            System.out.println("JSON salvo em: " + filePath);
        } catch (IOException e) {
            System.err.println("Erro ao salvar o JSON: " + e.getMessage());
        }
    }
}
