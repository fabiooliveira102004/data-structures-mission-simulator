package ToCruz.API;

import ToCruz.Estruturas.Array.ArrayUnorderedList;

import java.util.Iterator;

/**
 * Represents a mission in the simulation system, containing details such as buildings, connections, enemies,
 * input/output points, target, items, and the player.
 */
public class Mission implements MissionADT {
    private String cod_Mission;
    private int version;
    private ArrayUnorderedList<Building> building;
    private ArrayUnorderedList<Connections> connections;
    private ArrayUnorderedList<Enemie> enemies;
    private ArrayUnorderedList<Building> inputsOutputs;
    private Target target;
    private ArrayUnorderedList<Item> items;
    private Boolean targetAchieved = false;
    private Player player;

    /**
     * Default constructor for the Mission class.
     */
    public Mission() {
        this.cod_Mission = cod_Mission;
        this.version = version;
        this.building = building;
        this.connections = connections;
        this.enemies = enemies;
        this.inputsOutputs = inputsOutputs;
        this.target = target;
        this.items = items;
        this.targetAchieved = targetAchieved;
        this.player = player;
    }

    /**
     * Gets the player associated with the mission.
     *
     * @return the player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Sets the player associated with the mission.
     *
     * @param player the player to set
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * Gets the mission code.
     *
     * @return the mission code
     */
    public String getCod_Mission() {
        return cod_Mission;
    }

    /**
     * Sets the mission code.
     *
     * @param cod_Mission the mission code to set
     */
    public void setCod_Mission(String cod_Mission) {
        this.cod_Mission = cod_Mission;
    }

    /**
     * Gets the version of the mission.
     *
     * @return the version
     */
    public int getVersion() {
        return version;
    }

    /**
     * Sets the version of the mission.
     *
     * @param version the version to set
     */
    public void setVersion(int version) {
        this.version = version;
    }

    /**
     * Gets the list of buildings in the mission.
     *
     * @return the list of buildings
     */
    public ArrayUnorderedList<Building> getBuilding() {
        return building;
    }

    /**
     * Gets a building by its name.
     *
     * @param name the name of the building
     * @return the building with the specified name, or null if not found
     */
    public Building getBuildingByName(String name) {
        Iterator<Building> iterator = this.building.iterator();
        while (iterator.hasNext()) {
            Building building = iterator.next();
            if (building.getName().equals(name)) {
                return building;
            }
        }
        return null;
    }

    /**
     * Sets the list of buildings in the mission.
     *
     * @param building the list of buildings to set
     */
    public void setBuilding(ArrayUnorderedList<Building> building) {
        this.building = building;
    }

    /**
     * Gets the list of connections in the mission.
     *
     * @return the list of connections
     */
    public ArrayUnorderedList<Connections> getConnections() {
        return connections;
    }

    /**
     * Sets the list of connections in the mission.
     *
     * @param connections the list of connections to set
     */
    public void setConnections(ArrayUnorderedList<Connections> connections) {
        this.connections = connections;
    }

    /**
     * Gets the list of enemies in the mission.
     *
     * @return the list of enemies
     */
    public ArrayUnorderedList<Enemie> getEnemies() {
        return enemies;
    }

    /**
     * Sets the list of enemies in the mission.
     *
     * @param enemies the list of enemies to set
     */
    public void setEnemies(ArrayUnorderedList<Enemie> enemies) {
        this.enemies = enemies;
    }

    /**
     * Gets the input/output points in the mission.
     *
     * @return the input/output points
     */
    public ArrayUnorderedList<Building> getInputsOutputs() {
        return inputsOutputs;
    }

    /**
     * Gets the names of the input/output points in the mission.
     *
     * @return a list of names of input/output points
     */
    public ArrayUnorderedList<String> getInputsOutputsNames() {
        ArrayUnorderedList<String> nomes = new ArrayUnorderedList<>();
        if (inputsOutputs != null) {
            Iterator<Building> iterator = inputsOutputs.iterator();
            while (iterator.hasNext()) {
                Building building = iterator.next();
                nomes.addToRear(building.getName());
            }
        }
        return nomes;
    }

    /**
     * Sets the input/output points in the mission.
     *
     * @param inputsOutputs the input/output points to set
     */
    public void setInputsOutputs(ArrayUnorderedList<Building> inputsOutputs) {
        this.inputsOutputs = inputsOutputs;
    }

    /**
     * Gets the target of the mission.
     *
     * @return the target
     */
    public Target getTarget() {
        return target;
    }

    /**
     * Sets the target of the mission.
     *
     * @param target the target to set
     */
    public void setTarget(Target target) {
        this.target = target;
    }

    /**
     * Gets the list of items in the mission.
     *
     * @return the list of items
     */
    public ArrayUnorderedList<Item> getItems() {
        return items;
    }

    /**
     * Sets the list of items in the mission.
     *
     * @param items the list of items to set
     */
    public void setItems(ArrayUnorderedList<Item> items) {
        this.items = items;
    }

    /**
     * Checks if the mission target has been achieved.
     *
     * @return true if the target is achieved, false otherwise
     */
    public Boolean getTargetAchieved() {
        return targetAchieved;
    }

    /**
     * Sets whether the mission target is achieved.
     *
     * @param targetAchieved the target achieved status to set
     */
    public void setTargetAchieved(Boolean targetAchieved) {
        this.targetAchieved = targetAchieved;
    }

    /**
     * Returns a string representation of the mission.
     *
     * @return a string with mission details
     */
    @Override
    public String toString() {
        return "Mission{" +
                "cod_Mission='" + cod_Mission + '\'' +
                ", version=" + version +
                ", building=" + building +
                ", connections=" + connections +
                ", enemies=" + enemies +
                ", inputsOutputs=" + inputsOutputs +
                ", target=" + target +
                ", items=" + items +
                ", targetAchieved=" + targetAchieved +
                '}';
    }
}
