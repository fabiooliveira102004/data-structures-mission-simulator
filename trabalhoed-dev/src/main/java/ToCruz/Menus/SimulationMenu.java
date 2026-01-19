package ToCruz;

import ToCruz.API.Building;
import ToCruz.API.Enemie;
import ToCruz.API.Item;
import ToCruz.API.Mission;
import ToCruz.Estruturas.Array.ArrayUnorderedList;
import ToCruz.Simulacoes.Simulation;

import java.util.Iterator;
import java.util.Scanner;

/**
 * The {@code SimulationMenu} class provides functionality for displaying and navigating
 * through a simulation menu. It allows users to view available connections, select a division,
 * and interact with the current mission state.
 */
public class SimulationMenu {
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Displays the main simulation menu, showing the current division and available connections.
     *
     * @param mission         The current mission being simulated.
     * @param currentDivision The division where the player is currently located.
     * @return The name of the division selected by the player.
     */
    public String showMenu(Mission mission, String currentDivision) {
        Simulation simulation = new Simulation();
        int choice;

        displayCurrentState(mission, currentDivision);

        ArrayUnorderedList<String> availableConnections = simulation.getConnectionsDivisionsWithDetails(mission, currentDivision);
        if (availableConnections.isEmpty()) {
            handleNoAvailableConnections();
        }

        displayAvailableConnections(mission, availableConnections);

        choice = getDivisionChoice(availableConnections.size());
        return getSelectedDivision(availableConnections, choice);
    }

    /**
     * Displays the current state of the mission and the player's division.
     *
     * @param mission         The current mission being simulated.
     * @param currentDivision The division where the player is currently located.
     */
    private void displayCurrentState(Mission mission, String currentDivision) {
        System.out.println("\n=========================");
        System.out.println(">> Estado Atual:");
        System.out.println("- Divisão Atual: " + currentDivision);

        if (!mission.getTargetAchieved() && mission.getTarget().getDivision().equals(currentDivision)) {
            System.out.println("- Alvo nesta divisão: " + mission.getTarget().getDivision());
            System.out.println("-> Complete a missão interagindo com o alvo!");
        }
    }

    /**
     * Handles the scenario when there are no available connections for the player to move to.
     * Terminates the simulation with a message.
     */
    private void handleNoAvailableConnections() {
        System.out.println("Não há divisões disponíveis para se mover.");
        System.out.println("Fim da simulação.");
        System.exit(0);
    }


    /**
     * Displays the list of divisions available for the player to move to, along with details
     * such as enemies, items, and targets in each division.
     *
     * @param mission              The current mission being simulated.
     * @param availableConnections The list of available connections to other divisions.
     */
    private void displayAvailableConnections(Mission mission, ArrayUnorderedList<String> availableConnections) {
        int index = 1;
        System.out.println("\n>> Divisões Disponíveis:");

        Iterator<String> iterator = availableConnections.iterator();

        while (iterator.hasNext()) {
            String division = iterator.next();
            String details = getDivisionDetails(mission, division);
            System.out.println(index + ". " + division + " " + details);
            index++;
        }
    }

    /**
     * Retrieves the details of a specific division, including enemies, items, and its role
     * in the mission (e.g., target or exit).
     *
     * @param mission         The current mission being simulated.
     * @param currentDivision The division for which details are being retrieved.
     * @return A string containing the details of the division.
     */
    private String getDivisionDetails(Mission mission, String currentDivision) {
        StringBuilder details = new StringBuilder();
        int totalEnemyPower = 0;

        if (isTargetDivision(mission, currentDivision)) {
            details.append("(alvo) ");
        } else if (isExitDivision(mission, currentDivision)) {
            details.append("(saida) ");
        }

        Building building = mission.getBuildingByName(currentDivision);
        if (building != null) {
            Iterator<Enemie> iterator = building.getEnemies().iterator();
            while (iterator.hasNext()) {
                Enemie enemie = iterator.next();
                totalEnemyPower += enemie.getPower();
                details.append("(inimigo: ").append(enemie.getName()).append(") ");
            }
        }

        appendItemDetails(mission, currentDivision, details);

        if (totalEnemyPower > 0) {
            details.append("(poder: " + totalEnemyPower + ") ");
        }

        return details.toString();
    }

    /**
     * Checks if the specified division is the target division for the mission.
     *
     * @param mission  The current mission being simulated.
     * @param division The division to check.
     * @return {@code true} if the division is the target division, {@code false} otherwise.
     */
    private boolean isTargetDivision(Mission mission, String division) {
        return !mission.getTargetAchieved() && mission.getTarget().getDivision().equals(division);
    }

    /**
     * Checks if the specified division is an exit point for the mission.
     *
     * @param mission  The current mission being simulated.
     * @param division The division to check.
     * @return {@code true} if the division is an exit point, {@code false} otherwise.
     */
    private boolean isExitDivision(Mission mission, String division) {
        return mission.getTargetAchieved() && mission.getInputsOutputsNames().contains(division);
    }

    /**
     * Appends item details to the division description, including any items present in the division.
     *
     * @param mission  The current mission being simulated.
     * @param division The division for which item details are being added.
     * @param details  The {@link StringBuilder} to append the item details to.
     */
    private void appendItemDetails(Mission mission, String division, StringBuilder details) {
        Iterator<Item> iterator = mission.getItems().iterator();
        while (iterator.hasNext()) {
            Item item = iterator.next(); // Obtém o próximo item
            if (item.getDivision().equals(division)) {
                details.append("(").append(item.getType()).append(") ");
                break;
            }
        }

    }

    /**
     * Prompts the player to choose a division from the available options.
     *
     * @param numOptions The number of available divisions.
     * @return The player's choice as an integer.
     */
    private int getDivisionChoice(int numOptions) {
        int choice;
        System.out.print("\nEscolha a divisão para onde deseja mover-se (1-" + numOptions + "): ");
        choice = scanner.nextInt();

        while (choice < 1 || choice > numOptions) {
            System.out.println("Escolha inválida. Tente novamente.");
            System.out.print("Escolha (1-" + numOptions + "): ");
            choice = scanner.nextInt();
        }

        return choice;
    }

    /**
     * Retrieves the name of the division corresponding to the player's choice.
     *
     * @param availableConnections The list of available connections to other divisions.
     * @param choice               The player's choice as an integer.
     * @return The name of the selected division.
     * @throws IllegalStateException If an invalid state is encountered during selection.
     */
    private String getSelectedDivision(ArrayUnorderedList<String> availableConnections, int choice) {
        int index = 1;
        Iterator<String> iterator = availableConnections.iterator();
        while (iterator.hasNext()) {
            String division = iterator.next(); // Obtém o próximo elemento
            if (index == choice) {
                return division; // Retorna a divisão correspondente
            }
            index++;
        }
        throw new IllegalStateException("Erro ao selecionar a divisão.");
    }
}
