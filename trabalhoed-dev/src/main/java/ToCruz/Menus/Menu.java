package ToCruz.Menus;

import ToCruz.API.*;
import ToCruz.Estruturas.DirectionalNetwork;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Metodos.ImportJson;
import ToCruz.Simulacoes.AutomaticSimulation;
import ToCruz.Simulacoes.ManualSimulation;
import ToCruz.Simulacoes.Simulation;
import ToCruz.Utils.Map;

import java.io.UnsupportedEncodingException;
import java.util.Scanner;

import static ToCruz.Logs.JsonLogViewer.viewJsonLogs;

/**
 * The {@code Menu} class provides the main menu interface for managing simulations,
 * displaying maps, and handling user interaction for mission-related functionalities.
 */
public class Menu {
    private final Player player;

    /**
     * Constructs a {@code Menu} instance associated with a specific player.
     *
     * @param player The player interacting with the menu.
     */
    public Menu(Player player) {
        this.player = player;
    }

    /**
     * Displays the main menu interface and handles user interactions for various options
     * such as manual simulations, automatic simulations, viewing the map, and exiting.
     *
     * @throws EmptyCollectionException      If the data structures used in the simulation are empty.
     * @throws UnsupportedEncodingException  If the mission file encoding is not supported.
     */
    public void InicialMenu() throws EmptyCollectionException, UnsupportedEncodingException {
        Simulation simulation = new Simulation();
        ManualSimulation manualSimulation = new ManualSimulation();
        AutomaticSimulation automaticSimulation = new AutomaticSimulation();
        Map map = new Map();
        ImportJson importJson = new ImportJson("missao.json");
        Mission mission = importJson.getMission();
        Map mapUtil = new Map();

        DirectionalNetwork<String> network = mapUtil.loadMap(mission);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            try {
                System.out.println("===========================================");
                System.out.println("SIMULAÇÃO - MISSÃO: " + mission.getCod_Mission());
                System.out.println("===========================================");
                System.out.println("Escolha a opção:");
                System.out.println("1. Simulação Manual");
                System.out.println("2. Simulação Automática");
                System.out.println("3. Ver Mapa");
                System.out.println("4. Ver Logs JSON");
                System.out.println("5. Sair");
                System.out.print("Opção: ");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        manualSimulation.manualSimulation(mission, player);
                        break;
                    case 2:
                        automaticSimulation.AutomaticSimulation(mission, player);
                        break;
                    case 3:
                        System.out.println(network.toString());
                        break;
                    case 4:
                        viewJsonLogs();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Menu Fechado");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Ocorreu um erro: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }
}
