package ToCruz.Simulacoes;

import ToCruz.API.*;
import ToCruz.Estruturas.DirectionalNetwork;
import ToCruz.Estruturas.Exceptions.ElementNotFoundException;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.List.LinkedUnorderedList;
import ToCruz.Utils.Map;

import java.util.Iterator;

/**
 * The {@code AutomaticSimulation} class is responsible for automating the mission simulation process.
 * It calculates the best entry point, navigates towards the target, and finds the best exit after completing
 * the mission, taking into account the player's health and the paths between buildings.
 */
public class AutomaticSimulation {

    /**
     * Executes the automatic simulation of the mission. It determines the best entry point to reach the target,
     * moves the player towards the target, and then finds the best exit after the target is achieved.
     *
     * @param mission The mission to be simulated.
     * @param player The player object representing Tó Cruz.
     * @throws ElementNotFoundException If a path or element cannot be found.
     * @throws EmptyCollectionException If the collection of buildings or connections is empty.
     */
    public void AutomaticSimulation(Mission mission, Player player) throws ElementNotFoundException, EmptyCollectionException {
        Simulation simulation = new Simulation();
        Map map = new Map();
        DirectionalNetwork<String> graph = map.loadMap(mission);

        String bestEntry = findBestEntry(mission, graph);
        if (bestEntry == null) {
            System.out.println("Nenhuma entrada válida encontrada.");
            return;
        }

        String currentDivision = bestEntry;
        String targetDivision = mission.getTarget().getDivision();

        System.out.println("Inicio da melhor entrada: " + bestEntry);
        player.setLife(simulation.processDivision(mission, currentDivision, player, false));

        moveToTarget(mission, player, map, graph, simulation, currentDivision, targetDivision);

        if (mission.getTargetAchieved() && player.getLife() > 0) {
            findAndMoveToBestExit(mission, player, map, graph, simulation, targetDivision);
        }



    }

    /**
     * Finds the best entry point to the mission based on the shortest path to the target division.
     *
     * @param mission The mission containing the target division and available input/output buildings.
     * @param graph The graph representing the network of buildings and paths between them.
     * @return The name of the best entry point based on the shortest path to the target division, or null if no valid entry
     *         is found.
     */
    private String findBestEntry(Mission mission, DirectionalNetwork<String> graph) {
        String targetDivision = mission.getTarget().getDivision();
        double bestCost = Double.POSITIVE_INFINITY;
        String bestEntry = null;

        Iterator<Building> iterator = mission.getInputsOutputs().iterator();
        while (iterator.hasNext()) {
            Building entry = iterator.next();
            try {
                String entryName = entry.getName();
                System.out.println("Análise da entrada: " + entryName);

                Iterator<String> pathIterator = graph.iteratorShortestPath(entryName, targetDivision);
                if (pathIterator != null) {
                    System.out.print("Caminho encontrado: ");
                    while (pathIterator.hasNext()) {
                        System.out.print(pathIterator.next());
                        if (pathIterator.hasNext()) {
                            System.out.print(" -> ");
                        }
                    }
                    System.out.println();
                } else {
                    System.out.println("Nenhum caminho encontrado para " + entryName + " até " + targetDivision);
                }

                double goCost = graph.shortestPathWeight(entryName, targetDivision);
                if (goCost < bestCost) {
                    bestCost = goCost;
                    bestEntry = entryName;
                }

                System.out.println("Custo do caminho (" + entryName + " -> " + targetDivision + "): " + goCost);
                System.out.println();
            } catch (Exception e) {
                System.out.println("Erro ao calcular caminho: " + e.getMessage());
            } catch (EmptyCollectionException e) {
                throw new RuntimeException(e);
            }
        }
        return bestEntry;
    }

    /**
     * Moves the player towards the target division while monitoring their health.
     *
     * @param mission The mission containing the target division and the player's current location.
     * @param player The player object representing Tó Cruz, whose health and movement are tracked.
     * @param map The map object used to calculate the shortest path.
     * @param graph The graph representing the network of buildings and paths between them.
     * @param simulation The simulation object used to process each division the player enters.
     * @param currentDivision The current division where the player is located.
     * @param targetDivision The target division to which the player is moving.
     */
    private void moveToTarget(Mission mission, Player player, Map map, DirectionalNetwork<String> graph, Simulation simulation, String currentDivision, String targetDivision) {
        while (!mission.getTargetAchieved() && player.getLife() > 0) {
            LinkedUnorderedList<String> pathToTarget = map.findShortestPath(graph, currentDivision, targetDivision);
            if (pathToTarget == null || pathToTarget.isEmpty()) {
                System.out.println("Nenhum caminho disponível até ao alvo.");
                return;
            }

            System.out.println("Caminho até o alvo: " + pathToTarget + "\n");

            while (!pathToTarget.isEmpty()) {
                try {
                    String division = pathToTarget.removeFirst();
                    System.out.println("Mover para: " + division);

                    map = new Map();
                    graph = map.loadMap(mission);

                    player.setLife(simulation.processDivision(mission, division, player, false));
                    currentDivision = division;

                    if (player.getLife() <= 0) {
                        System.out.println("Vida esgotada! Missão fracassada.");
                        return;
                    }

                    if (division.equals(targetDivision)) {
                        System.out.println("Alvo capturado!\n");
                        mission.setTargetAchieved(true);
                        break;
                    }
                } catch (ElementNotFoundException | EmptyCollectionException e) {
                    System.out.println("Erro ao acessar caminho: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Finds and moves the player to the best exit point after the target has been achieved.
     *
     * @param mission The mission containing the target division and available exit buildings.
     * @param player The player object representing Tó Cruz, whose health and movement are tracked.
     * @param map The map object used to calculate the shortest path.
     * @param graph The graph representing the network of buildings and paths between them.
     * @param simulation The simulation object used to process each division the player enters.
     * @param targetDivision The target division where the player must reach before exiting.
     */
    private void findAndMoveToBestExit(Mission mission, Player player, Map map, DirectionalNetwork<String> graph, Simulation simulation, String targetDivision) {
        double bestCost = Double.POSITIVE_INFINITY;
        String bestExit = null;

        Iterator<Building> exitIterator = mission.getInputsOutputs().iterator();
        while (exitIterator.hasNext()) {
            Building exit = exitIterator.next();
            try {
                String exitName = exit.getName();
                System.out.println("Análise saída: " + exitName);

                Iterator<String> pathIterator = graph.iteratorShortestPath(targetDivision, exitName);
                if (pathIterator != null) {
                    System.out.print("Caminho encontrado: ");
                    while (pathIterator.hasNext()) {
                        System.out.print(pathIterator.next());
                        if (pathIterator.hasNext()) {
                            System.out.print(" -> ");
                        }
                    }
                    System.out.println();
                } else {
                    System.out.println("Nenhum caminho encontrado para a saída: " + exitName);
                }

                double exitCost = graph.shortestPathWeight(targetDivision, exitName);
                if (exitCost < bestCost) {
                    bestCost = exitCost;
                    bestExit = exitName;
                }

                System.out.println("Custo do caminho (" + targetDivision + " -> " + exitName + "): " + exitCost);
                System.out.println();
            } catch (Exception | EmptyCollectionException e) {
                System.out.println("Erro ao calcular saída: " + e.getMessage());
            }
        }

        if (bestExit == null) {
            System.out.println("Nenhuma saída válida encontrada.");
            return;
        }

        System.out.println("Melhor saída encontrada: " + bestExit);

        LinkedUnorderedList<String> pathToExit = map.findShortestPath(graph, targetDivision, bestExit);
        if (pathToExit == null || pathToExit.isEmpty()) {
            System.out.println("Nenhum caminho disponível até à saída.");
            return;
        }

        System.out.println("Caminho até a saída: " + pathToExit);

        while (!pathToExit.isEmpty()) {
            try {
                String division = pathToExit.removeFirst();
                System.out.println("Mover para: " + division);

                player.setLife(simulation.processDivision(mission, division, player, false));

                if (player.getLife() <= 0) {
                    System.out.println("Vida esgotada! Missão fracassada.");
                    return;
                }

                if (division.equals(bestExit)) {
                    System.out.println("Saída alcançada com sucesso!");
                    return;
                }

                pathToExit = map.findShortestPath(graph, division, bestExit);
            } catch (ElementNotFoundException | EmptyCollectionException e) {
                System.out.println("Erro ao acessar o caminho: " + e.getMessage());
                return;
            }
        }
    }
}
