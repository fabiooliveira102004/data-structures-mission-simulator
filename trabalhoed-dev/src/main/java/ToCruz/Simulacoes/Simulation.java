package ToCruz.Simulacoes;

import ToCruz.API.*;
import ToCruz.Estruturas.Array.ArrayUnorderedList;
import ToCruz.Estruturas.DirectionalNetwork;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.List.LinkedUnorderedList;
import ToCruz.Logs.*;
import ToCruz.Utils.Map;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Scanner;

public class Simulation{
    private MissionLog missionLog = new MissionLog();

    private final Scanner scanner = new Scanner(System.in);

    public void showBestPathTargetExit(Mission mission, String targetDivisionExit) throws EmptyCollectionException {
        Map map = new Map();
        DirectionalNetwork<String> grafo = map.loadMap(mission);

        String path = ""; // Para construir o caminho encontrado
        double cost = 0;  // Para registrar o custo

        if (!mission.getTargetAchieved()) {
            String targetDivision = mission.getTarget().getDivision();
            LinkedUnorderedList<String> targetPathExit = map.findShortestPath(grafo, targetDivisionExit, targetDivision);

            Iterator<String> iterator = targetPathExit.iterator();
            while (iterator.hasNext()) {
                String division = iterator.next();
                path += division + " -> ";
            }
            cost = grafo.shortestPathWeight(targetDivisionExit, targetDivision);
            path += "Alvo";
        } else {
            String targetDivision = mission.getTarget().getDivision();
            LinkedUnorderedList<String> targetPathExit = map.findShortestPath(grafo, targetDivision, targetDivisionExit);

            Iterator<String> iterator = targetPathExit.iterator();
            while (iterator.hasNext()) {
                String division = iterator.next();
                path += division + " -> ";
            }
            cost = grafo.shortestPathWeight(targetDivision, targetDivisionExit);
            path += "Saída";
        }

        // Registra a análise no log
        missionLog.addEntryAnalysis(new EntryAnalysis(targetDivisionExit, path, cost));

        System.out.println(path);
    }



    public void showBestPaths(Mission mission, String currentDivision, String targetExitDivision) {
        Map map = new Map();
        DirectionalNetwork<String> grafo = map.loadMap(mission);

        if (!mission.getTargetAchieved()) {
            System.out.println("Melhor caminho para o Alvo:");
            //showBestPathTargetExit(mission, targetExitDivision);
            showPath(grafo, currentDivision, targetExitDivision, "Alvo");
        } else {
            System.out.println("O alvo já foi capturado. Concluir a missão ao sair do edifício!");
            System.out.println("Melhor caminho para a Saida:");
            //showBestPathTargetExit(mission, targetExitDivision);
            showPath(grafo, currentDivision, targetExitDivision, "Saida");
        }

        Iterator<Item> iterator = mission.getItems().iterator();
        while (iterator.hasNext()) {
            Item item = iterator.next();
            if (item.getType().equals("kit de vida")) {
                System.out.println("Melhor caminho para o Kit de Vida em " + item.getDivision() + ":");
                showPath(grafo, currentDivision, item.getDivision(), "Kit de Vida");
            }
        }
    }

    private void showPath(DirectionalNetwork<String> grafo, String origin, String destination, String destinationDescription) {
        Map map = new Map();
        LinkedUnorderedList<String> way = map.findShortestPath(grafo, origin, destination);

        Iterator<String> iterator = way.iterator();
        while (iterator.hasNext()) {
            String division = iterator.next();
            System.out.print(division + " -> ");
        }
        System.out.println(destinationDescription);
    }


    public ArrayUnorderedList<String> getConnectionsDivisionsWithDetails(Mission mission, String currentDivision) {
        ArrayUnorderedList<String> connectedDivisions = new ArrayUnorderedList<>();

        Iterator<Connections> iterator = mission.getConnections().iterator();
        while (iterator.hasNext()) {
            Connections connections = iterator.next();
            if (connections.getOrigin().equals(currentDivision)) {
                connectedDivisions.addToRear(connections.getDestination());
            } else if (connections.getDestination().equals(currentDivision)) {
                connectedDivisions.addToRear(connections.getOrigin());
            }
        }

        return connectedDivisions;
    }


    public void moveEnemies(Mission mission, String currentDivision) {
        ArrayUnorderedList<Enemie> processedEnemies = new ArrayUnorderedList<>();

        Iterator<Building> buildingIterator = mission.getBuilding().iterator();
        while (buildingIterator.hasNext()) {
            Building currentBuilding = buildingIterator.next();

            if (currentBuilding.getName().equals(currentDivision)) {
                continue;
            }

            ArrayUnorderedList<Enemie> enemiesToMove = new ArrayUnorderedList<>();

            Iterator<Enemie> enemyIterator = currentBuilding.getEnemies().iterator();
            while (enemyIterator.hasNext()) {
                Enemie enemie = enemyIterator.next();

                if (!processedEnemies.contains(enemie)) {
                    enemiesToMove.addToRear(enemie);
                }
            }

            Iterator<Enemie> enemiesToMoveIterator = enemiesToMove.iterator();
            while (enemiesToMoveIterator.hasNext()) {
                Enemie enemie = enemiesToMoveIterator.next();

                ArrayUnorderedList<String> connectionLevel1 = getConnectionsBuildingsWithDetails(mission, currentBuilding.getName());
                ArrayUnorderedList<String> possibleBuildings = new ArrayUnorderedList<>();

                Iterator<String> connectionLevel1Iterator = connectionLevel1.iterator();
                while (connectionLevel1Iterator.hasNext()) {
                    String connection1 = connectionLevel1Iterator.next();
                    possibleBuildings.addToRear(connection1);

                    ArrayUnorderedList<String> connectionLevel2 = getConnectionsBuildingsWithDetails(mission, connection1);

                    Iterator<String> connectionLevel2Iterator = connectionLevel2.iterator();
                    while (connectionLevel2Iterator.hasNext()) {
                        String connection2 = connectionLevel2Iterator.next();
                        if (!possibleBuildings.contains(connection2) && !connection2.equals(currentBuilding.getName())) {
                            possibleBuildings.addToRear(connection2);
                        }
                    }
                }

                if (!possibleBuildings.isEmpty()) {
                    int randomIndex = (int) (Math.random() * possibleBuildings.size());
                    Iterator<String> possibleBuildingsIterator = possibleBuildings.iterator();
                    int currentIndex = 0;

                    while (possibleBuildingsIterator.hasNext()) {
                        String chosenBuildingName = possibleBuildingsIterator.next();
                        if (currentIndex == randomIndex) {
                            Building targetBuilding = mission.getBuildingByName(chosenBuildingName);
                            if (targetBuilding != null) {
                                currentBuilding.getEnemies().remove(enemie);
                                targetBuilding.addEnemy(enemie);
                                processedEnemies.addToRear(enemie);
                            }
                            break;
                        }
                        currentIndex++;
                    }
                }
            }
        }
    }


    private ArrayUnorderedList<String> getConnectionsBuildingsWithDetails(Mission mission, String buildingName) {
        ArrayUnorderedList<String> connections = new ArrayUnorderedList<>();

        Iterator<Connections> iterator = mission.getConnections().iterator();
        while (iterator.hasNext()) {
            Connections connection = iterator.next();
            if (connection.getOrigin().equals(buildingName)) {
                connections.addToRear(connection.getDestination());
            } else if (connection.getDestination().equals(buildingName)) {
                connections.addToRear(connection.getOrigin());
            }
        }
        return connections;
    }


    public int processDivision(Mission mission, String currentBuilding, Player player, boolean isManual) throws EmptyCollectionException {
        ManualSimulation manualSimulation = new ManualSimulation();
        System.out.println("Edifício Atual: " + currentBuilding + "\n");
        boolean enemiesFound = false;
        boolean targetFound = false;
        boolean itemsFound = false;
        boolean leftBuilding = false;

        Building building = mission.getBuildingByName(currentBuilding);
        if (building == null) {
            System.out.println("Edifício não encontrado: " + currentBuilding);
            return player.getLife();
        }

        MovementLog movement = new MovementLog(currentBuilding, player.getLife());

        //System.out.println("Edifício atual: " + building.getName());
        System.out.println("Inimigos neste edifício: ");
        Iterator<Enemie> enemyIterator = building.getEnemies().iterator();
        while (enemyIterator.hasNext()) {
            Enemie enemie = enemyIterator.next();
            movement.addEnemy(enemie.getName(), enemie.getLife(), enemie.getPower());
            System.out.println(" - Nome: " + enemie.getName() + ", Vida: " + enemie.getLife() + ", Poder: " + enemie.getPower());

            movement.addEnemy(enemie.getName(), enemie.getLife(), enemie.getPower());
        }

        if (!mission.getTargetAchieved() && mission.getTarget().getDivision().equals(currentBuilding)) {
            System.out.println("\nAlvo encontrado no edifício: " + currentBuilding);
            System.out.println("Alvo está na divisão: " + mission.getTarget().getDivision());
            targetFound = true;
            mission.setTargetAchieved(true);
        }


        // Processar inimigos no edifício
        ArrayUnorderedList<Enemie> enemiesRemaining = new ArrayUnorderedList<>();
        boolean fightingContinues = true;

        while (fightingContinues) {
            fightingContinues = false;

            Iterator<Enemie> fightingEnemyIterator = building.getEnemies().iterator();
            while (fightingEnemyIterator.hasNext()) {
                Enemie enemie = fightingEnemyIterator.next();
                enemiesFound = true;

                System.out.println("\n===============================================");
                System.out.println("- Inimigo encontrado: " + enemie.getName() + " (vida: " + enemie.getLife() + ", poder: " + enemie.getPower() + ")");

                enemie.receiveDamage(player.getPower());
                System.out.println("- Tó Cruz causou " + player.getPower() + " de dano ao inimigo!");

                if (enemie.getLife() <= 0) {
                    System.out.println("- Inimigo " + enemie.getName() + " foi eliminado!");
                } else {
                    //aqui a meio vai buscar um kit se levar com alguma bofetada na cara
                    if (!player.getBackpack().isEmpty()) {
                        Item usedItem = player.getBackpack().peek();
                        String itemType = usedItem.getType();
                        int itemPoints = usedItem.getPoints();

                        if (isManual) {
                            if ((player.getLife() + itemPoints) <= 100) {
                                System.out.print("Deseja usar o item '" + itemType + "' da backpack? (1-Sim / 2-Não): ");
                                int useItem = scanner.nextInt();

                                if (useItem == 1) {
                                    int lifeRecovered = Math.min(100 - player.getLife(), itemPoints);
                                    player.setLife(player.getLife() + lifeRecovered);
                                    System.out.println("Usou um " + itemType + " e recuperou " + lifeRecovered + " pontos de vida.");
                                    player.getBackpack().pop();
                                }
                            } else {
                                System.out.println("Vida cheia ou excederia o limite. Não é necessário usar o " + itemType + ".");
                            }
                        } else {
                            if ((player.getLife() + itemPoints) <= 100) {
                                int lifeRecovered = Math.min(100 - player.getLife(), itemPoints);
                                player.setLife(player.getLife() + lifeRecovered);
                                System.out.println("Usou automaticamente um " + itemType + " e recuperou " + lifeRecovered + " pontos de vida. Vida atual: "+ player.getLife());
                                player.getBackpack().pop();
                            }
                        }
                    }

                    //aqui o tó come o Cu do gajo
                    player.setLife(player.getLife() - enemie.getPower());

                    if (player.getLife() <= 0) {
                        System.out.println("- Tó Cruz sofreu " + enemie.getPower() + " de dano. Vida atual: 0");
                        System.out.println("\n===============================================");
                        System.out.println("Tó Cruz perdeu todos os pontos de vida. Missão fracassada!");
                        System.out.println("===============================================");

                        if (isManual){
                            finalizeSimulation("src/output/manual");
                        } else {
                            finalizeSimulation("src/output/automatic");
                        }

                        System.exit(0);
                    } else {
                        System.out.println("- Tó Cruz sofreu " + enemie.getPower() + " de dano. Vida atual: " + player.getLife());
                        moveEnemies(mission, currentBuilding);
                        System.out.println("Inimigos Movimentaram-se");
                    }

                    enemiesRemaining.addToRear(enemie);
                    fightingContinues = true;
                }
            }

            if (!enemiesFound) {
                System.out.println("Nenhum inimigo encontrado neste edifício.");
            }

            building.setEnemies(new ArrayUnorderedList<>());
            Iterator<Enemie> remainingEnemiesIterator = enemiesRemaining.iterator();
            while (remainingEnemiesIterator.hasNext()) {
                building.addEnemy(remainingEnemiesIterator.next());
            }
            enemiesRemaining = new ArrayUnorderedList<>();
        }

        if (enemiesFound && player.getLife() > 0) {
            System.out.println("\n===============================================");
            System.out.println("Todos os inimigos no edifício foram derrotados!");
            System.out.println("===============================================");
        }

        if (!enemiesFound) {
            System.out.println("\n===============================================");
            System.out.println("Nenhum inimigo encontrado neste edifício.");
            System.out.println("===============================================");
        }

        /*if (targetFound) {
            System.out.println("Alvo encontrado na divisão: " + mission.getTarget().getDivision());
            if (enemiesFound) {
                System.out.println("Não é possível interagir com o alvo enquanto houver inimigos.");
            } else {
                System.out.println("Nenhum inimigo restante. Interagindo com o alvo.");
                mission.setTargetAchieved(true);
                System.out.println("Alvo capturado! Agora, saia do edifício para concluir a missão.");
            }
        }*/


        if (targetFound) {
            System.out.println("- Alvo encontrado no edifício: " + mission.getTarget().getDivision());
            if (enemiesFound) {
                System.out.println("- Não é possível interagir com o alvo enquanto houver inimigos.");
            } else {
                System.out.println("- Interagindo com o alvo: " + mission.getTarget().getType());
                System.out.println("Alvo capturado! Agora, saia do edifício para concluir a missão.");
                mission.setTargetAchieved(true);

                if (isManual) {
                    manualSimulation.manualSimulation(mission, player); // Chamar aqui, após todos os processamentos.
                }
            }
        } else if (!enemiesFound) {
            System.out.println("- Não há inimigos ou alvo neste edifício.");
        }


        // Processar itens no edifício
        ArrayUnorderedList<Item> itemsRemaining = new ArrayUnorderedList<>();
        Iterator<Item> itemIterator = mission.getItems().iterator();
        while (itemIterator.hasNext()) {
            Item item = itemIterator.next();
            if (item.getDivision().equals(currentBuilding)) {
                itemsFound = true;
                movement.addItem(item.getType());
                System.out.println("- Item encontrado: " + item.getType());

                if (item.getType().equals("kit de vida")) {
                    player.getBackpack().push(item);
                    System.out.println("- Kit de vida armazenado na mochila.");
                } else if (item.getType().equals("colete")) {
                    player.setLife(player.getLife() + item.getPoints());
                    System.out.println("- Colete encontrado! Pontos de vida aumentados em " + item.getPoints() + ".");
                } else {
                    player.getBackpack().push(item);
                }
            } else {
                itemsRemaining.addToRear(item);
            }
        }
        mission.setItems(itemsRemaining);

        if (!itemsFound) {
            System.out.println("- Não há itens neste edifício.");
        }

        // Verificar saída do edifício
        Iterator<Building> inputOutputIterator = mission.getInputsOutputs().iterator();
        while (inputOutputIterator.hasNext()) {
            Building inputOutput = inputOutputIterator.next();
            if (inputOutput.getName().equals(currentBuilding)) {
                leftBuilding = true;
                break;
            }
        }

        if (player.getLife() > 0) {
            missionLog.setMissionResult("Missão concluída com sucesso!");
        } else if (player.getLife() <= 0) {
            missionLog.setMissionResult("Tó Cruz perdeu todos os pontos de vida. Missão fracassada!");
        }

        if (mission.getTargetAchieved() && leftBuilding) {
            System.out.println("Missão concluída com sucesso! Tó Cruz saiu do edifício com o alvo.");
            if (isManual){
                finalizeSimulation("src/output/manual");
            } else {
                finalizeSimulation("src/output/automatic");
            }

            System.exit(0);
        }

        System.out.println("Vida atual: " + player.getLife());



        missionLog.addMovement(movement);
        return player.getLife();
    }

    public void finalizeSimulation(String directoryPath) {
        // Gerar uma versão baseada na data/hora
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filePath = directoryPath + "Simulation_log_" + timestamp + ".json";

        // Exportar o log usando JsonExporter
        JsonExporter.exportLogToJson(missionLog, filePath);
    }
}
