/*package ToCruz.Utils;

import ToCruz.API.Building;
import ToCruz.API.Mission;
import ToCruz.Estruturas.Array.ArrayUnorderedList;
import ToCruz.Estruturas.Network;

public class RendererMap {

    public static void showMap(Mission mission, String currentDivision) {
        Map map = new Map();
        Network<String> grafo = map.loadMap(mission);

        System.out.println("\n==============================");
        System.out.println("Mapa Atual");
        System.out.println("==============================");

        ArrayUnorderedList<Building> edificios = mission.getBuilding();
        for (Building building : edificios) {
            String nomeDivisao = building.getName();
            System.out.print("Divisão: " + nomeDivisao);

            if (nomeDivisao.equals(currentDivision)) {
                System.out.print(" (Atual)");
            }

            System.out.print("\nConexões: ");
            ArrayUnorderedList<String> conexoes = getConnections(grafo, nomeDivisao);

            if (conexoes.isEmpty()) {
                System.out.print("Nenhuma");
            } else {
                for (String conexao : conexoes) {
                    System.out.print(conexao + " ");
                }
            }

            System.out.println("\n------------------------------");
        }
    }

    private static ArrayUnorderedList<String> getConnections(Network<String> grafo, String divisao) {
        ArrayUnorderedList<String> conexoes = new ArrayUnorderedList<>();
        int index = grafo.getIndex(divisao);

        if (index != -1) {
            for (int i = 0; i < grafo.size(); i++) {
                if (grafo.adjMatrix[index][i] != Double.POSITIVE_INFINITY) {
                    conexoes.addToRear((String) grafo.vertices[i]);
                }
            }
        }

        return conexoes;
    }
}
*/