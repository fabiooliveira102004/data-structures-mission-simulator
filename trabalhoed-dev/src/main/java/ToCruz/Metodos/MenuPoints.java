package ToCruz.Metodos;

/**
 * The {@code MenuPoints} class is responsible for displaying the life points of a player
 * in a formatted manner during the simulation.
 */
public class MenuPoints {

    /**
     * Displays the player's current life points in a formatted output.
     *
     * @param lifePoints The current life points of the player.
     */
    public void showPoints(int lifePoints) {
        System.out.println("\n=========================");
        System.out.println("Pontos de Vida: " + lifePoints);
        System.out.println("=========================");
    }
}
