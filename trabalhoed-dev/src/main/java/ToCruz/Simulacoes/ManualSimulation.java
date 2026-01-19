package ToCruz.Simulacoes;

import ToCruz.API.Building;
import ToCruz.API.Item;
import ToCruz.API.Mission;
import ToCruz.API.Player;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.Stack.ArrayStack;
import ToCruz.Estruturas.Stack.LinkedStack;
import ToCruz.Estruturas.Stack.StackADT;
import ToCruz.Metodos.MenuPoints;
import ToCruz.SimulationMenu;

import java.util.Iterator;
import java.util.Scanner;
import java.util.Stack;

/**
 * The {@code ManualSimulation} class provides the logic for executing manual mission simulations
 * in the game. It guides the player through the mission step-by-step, allowing decisions to be
 * made interactively, including movement, handling items, and confronting enemies.
 */
public class ManualSimulation {
    public void manualSimulation(Mission mission, Player player) throws EmptyCollectionException {
        Simulation simulation = new Simulation();
        MenuPoints menuPoints = new MenuPoints();

        int index = 1, choice;
        String currentDivision = null;
        String exitDivision = null;
        String targetDivision = mission.getTarget().getDivision();
        Scanner scanner = new Scanner(System.in);
        SimulationMenu menu = new SimulationMenu();
        MenuPoints methodPoints = new MenuPoints();

        Iterator<Building> iterator = mission.getInputsOutputs().iterator();

        if (!mission.getTargetAchieved()){
            System.out.println("Melhor caminho para o alvo por cada entrada:");

            //MOSTRA CAMINHO POR ENTRADAS
            while (iterator.hasNext()) {
                Building entry = iterator.next();
                String entryName = entry.getName();

                System.out.print(index + ". ");
                simulation.showBestPathTargetExit(mission, entryName);
                index++;
            }

            iterator = mission.getInputsOutputs().iterator();
            System.out.println("\nEscolha a entrada para iniciar a missão:");


            index = 1;
            while (iterator.hasNext()) {
                Building entry = iterator.next();
                System.out.println(index + ". " + entry.getName());
                index++;
            }

            System.out.print("Escolha (1-" + (index - 1) + "): ");

            choice = scanner.nextInt();

            while (choice < 1 && choice >= index) {
                System.out.println("Opção inválida! Tente novamente.");
                System.out.print("Escolha (1-" + (index - 1) + "): ");
                choice = scanner.nextInt();
            }

            iterator = mission.getInputsOutputs().iterator();

            index = 1;
            while (iterator.hasNext()) {
                Building entry = iterator.next();
                if (index == choice) {
                    currentDivision = entry.getName();
                    break;
                }
                index++;
            }

            //fazem aqui o movimento sexy
            simulation.moveEnemies(mission, currentDivision);
            //simulation.moveEnemies(mission, currentDivision);

            while (player.getLife() > 0 && !mission.getTargetAchieved()) {
                menuPoints.showPoints(player.getLife());
                simulation.showBestPaths(mission, currentDivision, targetDivision);
                currentDivision = menu.showMenu(mission, currentDivision);

                player.setLife(simulation.processDivision(mission, currentDivision, player, true));


                if (!player.getBackpack().isEmpty()) {
                    Item usedItem = player.getBackpack().peek();
                    String itemType = usedItem.getType();
                    int itemPoints = usedItem.getPoints();

                    if ((player.getLife() + itemPoints) <= 100) {
                        System.out.print("Deseja usar o item '" + itemType + "' da backpack? (1-Sim / 2-Não): ");
                        int useItem = scanner.nextInt();

                        if (useItem == 1) {
                            if (usedItem.getType().equals("kit de vida")) {
                                int lifeRecovered = Math.min(100 - player.getLife(), usedItem.getPoints());
                                player.setLife(player.getLife() + lifeRecovered);
                                System.out.println("Usou um " + usedItem.getType() + " e recuperou " + lifeRecovered + " pontos de vida.");
                                player.getBackpack().pop();
                            } else if (usedItem.getType().equals("colete")) {
                                player.setLife(player.getLife() + usedItem.getPoints()); // Coletes podem ultrapassar 100.
                                System.out.println("Usou um colete e aumentou sua vida em " + usedItem.getPoints() + " pontos.");
                            }
                        }
                    }
                }

                simulation.moveEnemies(mission, currentDivision);
            }
        }

        if (mission.getTargetAchieved()) {
            System.out.println("Melhor caminho para a saída:");

            iterator = mission.getInputsOutputs().iterator();
            while (iterator.hasNext()) {
                Building exit = iterator.next();
                String exitName = exit.getName();

                System.out.print(index + ". ");
                simulation.showBestPathTargetExit(mission, exitName);
                index++;
            }

            iterator = mission.getInputsOutputs().iterator();
            System.out.println("\nEscolha a saida para terminar a missão:");

            index = 1;
            while (iterator.hasNext()) {
                Building exit = iterator.next();
                System.out.println(index + ". " + exit.getName());
                index++;
            }

            System.out.print("Escolha (1-" + (index - 1) + "): ");

            choice = scanner.nextInt();

            while (choice < 1 && choice >= index) {
                System.out.println("Opção inválida! Tente novamente.");
                System.out.print("Escolha (1-" + (index - 1) + "): ");
                choice = scanner.nextInt();
            }

            iterator = mission.getInputsOutputs().iterator();

            index = 1;
            while (iterator.hasNext()) {
                Building exit = iterator.next();
                if (index == choice) {
                    exitDivision = exit.getName();
                    break;
                }
                index++;
            }

            currentDivision = targetDivision;

            while (player.getLife() > 0 && !currentDivision.equals(exitDivision)) {
                menuPoints.showPoints(player.getLife());
                simulation.showBestPaths(mission, currentDivision, exitDivision);
                currentDivision = menu.showMenu(mission, currentDivision);
                player.setLife(simulation.processDivision(mission, currentDivision, player, true));


                if (!player.getBackpack().isEmpty()) {
                    Item usedItem = player.getBackpack().peek();
                    String itemType = usedItem.getType();
                    int itemPoints = usedItem.getPoints();

                    if ((player.getLife() + itemPoints) <= 100) {
                        System.out.print("Deseja usar o item '" + itemType + "' da backpack? (1-Sim / 2-Não): ");
                        int useItem = scanner.nextInt();

                        if (useItem == 1) {
                            if (usedItem.getType().equals("kit de vida")) {
                                int lifeRecovered = Math.min(100 - player.getLife(), usedItem.getPoints());
                                player.setLife(player.getLife() + lifeRecovered);
                                System.out.println("Usou um " + usedItem.getType() + " e recuperou " + lifeRecovered + " pontos de vida.");
                                player.getBackpack().pop();
                            } else if (usedItem.getType().equals("colete")) {
                                player.setLife(player.getLife() + usedItem.getPoints());
                                System.out.println("Usou um colete e aumentou sua vida em " + usedItem.getPoints() + " pontos.");
                            }
                        }
                    }
                }
                simulation.moveEnemies(mission, currentDivision);
            }
        }

        simulation.finalizeSimulation("automatic_simulation_log.json");

    }
}
