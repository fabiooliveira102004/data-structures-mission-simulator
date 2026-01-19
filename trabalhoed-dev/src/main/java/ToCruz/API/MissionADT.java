package ToCruz.API;

import ToCruz.Estruturas.Array.ArrayUnorderedList;

/**
 * Defines the contract for a mission in the simulation system.
 * A mission includes details about buildings, connections, enemies, items, target, and the player.
 */
public interface MissionADT {

    /**
     * Gets the mission code.
     *
     * @return the mission code
     */
    String getCod_Mission();

    /**
     * Sets the mission code.
     *
     * @param cod_Mission the mission code to set
     */
    void setCod_Mission(String cod_Mission);

    /**
     * Gets the version of the mission.
     *
     * @return the mission version
     */
    int getVersion();

    /**
     * Sets the version of the mission.
     *
     * @param version the mission version to set
     */
    void setVersion(int version);

    /**
     * Gets the list of buildings in the mission.
     *
     * @return a list of buildings
     */
    ArrayUnorderedList<Building> getBuilding();

    /**
     * Sets the list of buildings in the mission.
     *
     * @param building a list of buildings to set
     */
    void setBuilding(ArrayUnorderedList<Building> building);

    /**
     * Gets a building by its name.
     *
     * @param name the name of the building
     * @return the building with the specified name, or null if not found
     */
    Building getBuildingByName(String name);

    /**
     * Gets the list of connections in the mission.
     *
     * @return a list of connections
     */
    ArrayUnorderedList<Connections> getConnections();

    /**
     * Sets the list of connections in the mission.
     *
     * @param connections a list of connections to set
     */
    void setConnections(ArrayUnorderedList<Connections> connections);

    /**
     * Gets the list of enemies in the mission.
     *
     * @return a list of enemies
     */
    ArrayUnorderedList<Enemie> getEnemies();

    /**
     * Sets the list of enemies in the mission.
     *
     * @param enemies a list of enemies to set
     */
    void setEnemies(ArrayUnorderedList<Enemie> enemies);

    /**
     * Gets the input/output points in the mission.
     *
     * @return a list of input/output buildings
     */
    ArrayUnorderedList<Building> getInputsOutputs();

    /**
     * Gets the names of the input/output points in the mission.
     *
     * @return a list of names of input/output buildings
     */
    ArrayUnorderedList<String> getInputsOutputsNames();

    /**
     * Sets the input/output points in the mission.
     *
     * @param inputsOutputs a list of input/output buildings to set
     */
    void setInputsOutputs(ArrayUnorderedList<Building> inputsOutputs);

    /**
     * Gets the target of the mission.
     *
     * @return the mission target
     */
    Target getTarget();

    /**
     * Sets the target of the mission.
     *
     * @param target the mission target to set
     */
    void setTarget(Target target);

    /**
     * Gets the list of items in the mission.
     *
     * @return a list of items
     */
    ArrayUnorderedList<Item> getItems();

    /**
     * Sets the list of items in the mission.
     *
     * @param items a list of items to set
     */
    void setItems(ArrayUnorderedList<Item> items);

    /**
     * Checks if the mission target has been achieved.
     *
     * @return true if the target is achieved, false otherwise
     */
    Boolean getTargetAchieved();

    /**
     * Sets whether the mission target has been achieved.
     *
     * @param targetAchieved true if the target is achieved, false otherwise
     */
    void setTargetAchieved(Boolean targetAchieved);

    /**
     * Gets the player associated with the mission.
     *
     * @return the player
     */
    Player getPlayer();

    /**
     * Sets the player associated with the mission.
     *
     * @param player the player to set
     */
    void setPlayer(Player player);

    /**
     * Returns a string representation of the mission.
     *
     * @return a string describing the mission
     */
    @Override
    String toString();
}
