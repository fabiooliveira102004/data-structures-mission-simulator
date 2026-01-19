package ToCruz.API;

import ToCruz.Estruturas.Array.ArrayUnorderedList;

/**
 * Represents a building with a name and a list of enemies.
 * This class is part of the mission simulation system for Tó Cruz.
 */
public class Building implements BuildingADT {
    private String name;
    private ArrayUnorderedList<Enemie> enemies;

    /**
     * Constructs a Building with the specified name.
     *
     * @param name the name of the building
     */
    public Building(String name) {
        this.name = name;
        this.enemies = new ArrayUnorderedList<>();
    }

    /**
     * Retrieves the list of enemies in the building.
     *
     * @return the list of enemies
     */
    public ArrayUnorderedList<Enemie> getEnemies() {
        return enemies;
    }

    /**
     * Sets the list of enemies for the building.
     *
     * @param enemies the list of enemies to set
     */
    public void setEnemies(ArrayUnorderedList<Enemie> enemies) {
        this.enemies = enemies;
    }

    /**
     * Retrieves the name of the building.
     *
     * @return the name of the building
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the name of the building.
     *
     * @param name the new name of the building
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds an enemy to the building.
     *
     * @param enemie the enemy to add
     */
    public void addEnemy(Enemie enemie) {
        this.enemies.addToRear(enemie);
    }

    /**
     * Returns a string representation of the building.
     *
     * @return a string with the building's name and enemies
     */
    @Override
    public String toString() {
        return "Building{" +
                "name='" + name + '\'' +
                ", enemies=" + enemies +
                '}';
    }
}
