package ToCruz.Utils;

import ToCruz.API.Enemie;
import ToCruz.API.Mission;
import ToCruz.API.Building;
import ToCruz.API.Connections;
import ToCruz.Estruturas.DirectionalNetwork;
import ToCruz.Estruturas.List.LinkedUnorderedList;

import java.util.Iterator;

/**
 * The {@code Map} class provides utility methods for creating and managing a directional network
 * of buildings and their connections within a mission. It supports the construction of graphs
 * representing the mission layout, calculating paths, and initializing networks with custom data.
 */
public class Map {

    /**
     * Constructs a directional network based on the buildings and connections in the given mission.
     * Each connection's weight is determined by the total enemy power in the destination building.
     *
     * @param mission The mission containing building and connection data.
     * @return A {@code DirectionalNetwork<String>} representing the mission layout.
     */
    public DirectionalNetwork<String> loadMap(Mission mission) {
        DirectionalNetwork<String> network = new DirectionalNetwork<>();

        Iterator<Building> buildingIterator = mission.getBuilding().iterator();
        while (buildingIterator.hasNext()) {
            Building building = buildingIterator.next();
            network.addVertex(building.getName());
        }

        Iterator<Connections> connectionIterator = mission.getConnections().iterator();
        while (connectionIterator.hasNext()) {
            Connections connection = connectionIterator.next();

            String origin = connection.getOrigin();
            String destination = connection.getDestination();

            double originEnemyPower = 0.0;
            Building originBuilding = mission.getBuildingByName(origin);
            if (originBuilding != null) {
                Iterator<Enemie> originEnemyIterator = originBuilding.getEnemies().iterator();
                while (originEnemyIterator.hasNext()) {
                    Enemie enemy = originEnemyIterator.next();
                    originEnemyPower += enemy.getPower();
                }
            }

            double destinationEnemyPower = 0.0;
            Building destinationBuilding = mission.getBuildingByName(destination);
            if (destinationBuilding != null) {
                Iterator<Enemie> destinationEnemyIterator = destinationBuilding.getEnemies().iterator();
                while (destinationEnemyIterator.hasNext()) {
                    Enemie enemy = destinationEnemyIterator.next();
                    destinationEnemyPower += enemy.getPower();
                }
            }

            network.addEdge(origin, destination, destinationEnemyPower);
            network.addEdge(destination, origin, originEnemyPower);
        }

        return network;
    }

    /**
     * Calculates the shortest path between two points in the graph.
     *
     * @param grafo  The directional network representing the mission layout.
     * @param inicio The starting point.
     * @param destino The destination point.
     * @return A {@code LinkedUnorderedList<String>} containing the nodes in the shortest path.
     */
    public LinkedUnorderedList<String> findShortestPath(DirectionalNetwork<String> grafo, String inicio, String destino) {
        Iterator<String> iteradorCaminho = grafo.iteratorShortestPath(inicio, destino);
        LinkedUnorderedList<String> caminho = new LinkedUnorderedList<>();

        while (iteradorCaminho != null && iteradorCaminho.hasNext()) {
            caminho.addToRear(iteradorCaminho.next());
        }

        return caminho;
    }


    /**
     * Constructs a directional network from a given set of divisions and an adjacency matrix.
     *
     * @param divisions An array of division names.
     * @param adjacencyMatrix A 2D array representing the weights of connections between divisions.
     * @return A {@code DirectionalNetwork<String>} representing the graph.
     */
    public DirectionalNetwork<String> loadMapWithDivisions(String[] divisions, double[][] adjacencyMatrix) {
        DirectionalNetwork<String> network = new DirectionalNetwork<>();

        for (String division : divisions) {
            network.addVertex(division);
        }

        for (int i = 0; i < adjacencyMatrix.length; i++) {
            for (int j = 0; j < adjacencyMatrix[i].length; j++) {
                if (adjacencyMatrix[i][j] != Double.POSITIVE_INFINITY && i != j) {
                    network.addEdge(divisions[i], divisions[j], adjacencyMatrix[i][j]);
                }
            }
        }
        return network;
    }
}
