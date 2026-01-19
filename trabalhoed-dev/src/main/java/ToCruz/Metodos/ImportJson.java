package ToCruz.Metodos;

import ToCruz.API.*;
import ToCruz.Estruturas.Array.ArrayUnorderedList;
import com.github.cliftonlabs.json_simple.JsonArray;
import com.github.cliftonlabs.json_simple.JsonException;
import com.github.cliftonlabs.json_simple.JsonObject;
import com.github.cliftonlabs.json_simple.Jsoner;

import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;

/**
 * The {@code ImportJson} class is responsible for loading mission data from a JSON file
 * and creating corresponding objects for the mission, buildings, enemies, connections, items, and target.
 */
public class ImportJson {

    private Mission mission;

    /**
     * Constructs an {@code ImportJson} instance and loads mission data from the specified JSON file.
     *
     * @param filePath The path to the JSON file containing mission data.
     */
    public ImportJson(String filePath) {
        try (FileReader reader = new FileReader(filePath)) {
            JsonObject missionJson = (JsonObject) Jsoner.deserialize(reader);

            this.mission = new Mission();
            mission.setCod_Mission((String) missionJson.get("cod-missao"));
            mission.setVersion(((Number) missionJson.get("versao")).intValue());

            // Carregar edifícios e inimigos
            // Carregar edifícios
            ArrayUnorderedList<Building> buildings = new ArrayUnorderedList<>();
            JsonArray buildingsJson = (JsonArray) missionJson.get("edificio");

            // Criar edifícios e adicioná-los à lista
            for (Object obj : buildingsJson) {
                String buildingName = obj.toString();
                Building building = new Building(buildingName);
                buildings.addToRear(building);
            }

            // Carregar inimigos e associá-los aos edifícios
            JsonArray enemiesJson = (JsonArray) missionJson.get("inimigos");
            for (Object enemyObj : enemiesJson) {
                JsonObject enemyJson = (JsonObject) enemyObj;

                // Criar o inimigo
                Enemie enemy = new Enemie(
                        enemyJson.get("nome").toString(),
                        ((Number) enemyJson.get("poder")).intValue(),
                        ((Number) enemyJson.get("vida")).intValue()
                );

                // Associar o inimigo ao edifício correspondente
                String buildingName = enemyJson.get("divisao").toString();
                Iterator<Building> iterator = buildings.iterator();
                while (iterator.hasNext()) {
                    Building building = iterator.next(); // Obtém o próximo Building
                    if (building.getName().equals(buildingName)) {
                        building.addEnemy(enemy);
                        break; // Inimigo associado, pode sair do loop
                    }
                }

            }

            // Configurar os edifícios na missão
            mission.setBuilding(buildings);



            /*ArrayUnorderedList<Building> building = new ArrayUnorderedList<>();
            JsonArray buildingJson = (JsonArray) missionJson.get("edificio");
            for (Object obj : buildingJson) {
                building.addToRear(new Building(obj.toString()));
            }
            mission.setBuilding(building);*/

            ArrayUnorderedList<Connections> connections = new ArrayUnorderedList<>();
            JsonArray connecionsJson = (JsonArray) missionJson.get("ligacoes");
            for (Object obj : connecionsJson) {
                JsonArray ligacaoArray = (JsonArray) obj;
                connections.addToRear(new Connections(
                        ligacaoArray.get(0).toString(),
                        ligacaoArray.get(1).toString()
                ));
            }
            mission.setConnections(connections);

            /*ArrayUnorderedList<Enemie> enemies = new ArrayUnorderedList<>();
            JsonArray enemiesJson = (JsonArray) missionJson.get("inimigos");
            for (Object obj : enemiesJson) {
                JsonObject enemie = (JsonObject) obj;
                enemies.addToRear(new Enemie(
                        enemie.get("nome").toString(),
                        ((Number) enemie.get("poder")).intValue(),
                        50, // Valor inicial de vida dos enemies
                        enemie.get("divisao").toString()
                ));
            }
            //mission.getPlayer().setPower(30);
            mission.setEnemies(enemies);*/

            ArrayUnorderedList<Building> inputsOutputs = new ArrayUnorderedList<>();
            JsonArray inputsJson = (JsonArray) missionJson.get("entradas-saidas");
            for (Object obj : inputsJson) {
                inputsOutputs.addToRear(new Building(obj.toString()));
            }
            mission.setInputsOutputs(inputsOutputs);

            JsonObject targetJson = (JsonObject) missionJson.get("alvo");
            mission.setTarget(new Target(
                    targetJson.get("divisao").toString(),
                    targetJson.get("tipo").toString()
            ));

            ArrayUnorderedList<Item> items = new ArrayUnorderedList<>();
            JsonArray itemsJson = (JsonArray) missionJson.get("itens");

            for (Object obj : itemsJson) {
                JsonObject item = (JsonObject) obj;

                int pointsRecovered = 0;
                int extraPoints = 0;

                if (item.containsKey("pontos-recuperados")) {
                    pointsRecovered = ((Number) item.get("pontos-recuperados")).intValue();
                }

                if (item.containsKey("pontos-extra")) {
                    extraPoints = ((Number) item.get("pontos-extra")).intValue();
                }

                Item novoItem = new Item(
                        item.get("divisao").toString(),
                        pointsRecovered,
                        extraPoints,
                        item.get("tipo").toString()
                );

                items.addToRear(novoItem);
            }
            mission.setItems(items);

            //DEBUG

            /*System.out.println("Itens carregados: " + mission.getItens());

            System.out.println("Missão carregada com sucesso:");
            System.out.println("Divisões (edificio): " + mission.getEdificio());
            System.out.println("Ligações: " + mission.getLigacoes());
            System.out.println("Inimigos: " + mission.getInimigos());
            System.out.println("Itens: " + mission.getItens());
            System.out.println("Alvo: " + mission.getAlvo());*/

        } catch (IOException | JsonException e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns the loaded mission object.
     *
     * @return The mission object containing all mission-related data.
     */
    public Mission getMission() {
        return this.mission;
    }
}
