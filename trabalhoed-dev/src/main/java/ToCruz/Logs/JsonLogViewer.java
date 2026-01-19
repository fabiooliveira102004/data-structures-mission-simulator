package ToCruz.Logs;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class JsonLogViewer {

    private static final String LOG_DIRECTORY = "src/output";

    /**
     * Lists all JSON log files in the output directory and allows the user to view their content.
     */
    public static void viewJsonLogs() {
        File directory = new File(LOG_DIRECTORY);
        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Nenhum log JSON encontrado.");
            return;
        }

        File[] files = directory.listFiles((dir, name) -> name.endsWith(".json"));
        if (files == null || files.length == 0) {
            System.out.println("Nenhum ficheiro JSON encontrado na pasta.");
            return;
        }

        System.out.println("Ficheiros JSON disponíveis:");
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ". " + files[i].getName());
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Escolha um ficheiro para visualizar (ou 0 para voltar): ");
        int choice = scanner.nextInt();

        if (choice == 0) {
            return;
        }

        if (choice < 1 || choice > files.length) {
            System.out.println("Opção inválida!");
            return;
        }

        File selectedFile = files[choice - 1];
        try (BufferedReader reader = new BufferedReader(new FileReader(selectedFile))) {
            System.out.println("Conteúdo de " + selectedFile.getName() + ":");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o ficheiro: " + e.getMessage());
        }
    }
}
