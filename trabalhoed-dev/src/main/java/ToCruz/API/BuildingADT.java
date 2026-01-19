package ToCruz.API;

import ToCruz.Estruturas.Array.ArrayUnorderedList;

/**
 * Interface defining the operations for a building.
 * Represents the contract for managing buildings in the simulation system.
 */
public interface BuildingADT {

    /**
     * Retrieves the name of the building.
     *
     * @return the name of the building
     */
    String getName();

    /**
     * Updates the name of the building.
     *
     * @param name the new name of the building
     */
    void setName(String name);

    /**
     * Retrieves the list of enemies in the building.
     *
     * @return the list of enemies
     */
    ArrayUnorderedList<Enemie> getEnemies();

    /**
     * Sets the list of enemies for the building.
     *
     * @param enemies the list of enemies to set
     */
    void setEnemies(ArrayUnorderedList<Enemie> enemies);

    /**
     * Adds an enemy to the building.
     *
     * @param enemie the enemy to add
     */
    void addEnemy(Enemie enemie);

    /**
     * Returns a string representation of the building.
     *
     * @return a string with the building's name and enemies
     */
    @Override
    String toString();
}
