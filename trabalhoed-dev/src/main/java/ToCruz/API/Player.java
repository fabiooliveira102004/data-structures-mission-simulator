package ToCruz.API;

import ToCruz.Estruturas.Stack.ArrayStack;
import ToCruz.Estruturas.Stack.LinkedStack;

import java.io.Serializable;

/**
 * Represents the player in the mission simulation.
 * The player has a name, life points, power, and a backpack for carrying items.
 */
public class Player implements PlayerADT {
    private String name;
    private int life;
    private int power;
    private ArrayStack<Item> backpack;

    /**
     * Constructs a Player with a specified backpack and default attributes.
     *
     * <ul>
     *     <li>Name: "Tó Cruz"</li>
     *     <li>Life: 100 points</li>
     *     <li>Power: 30 points</li>
     * </ul>
     *
     * @param backpack the backpack used by the player to store items
     */
    public Player(ArrayStack<Item> backpack) {
        this.name = "Tó Cruz";
        this.life = 100;
        this.power = 30;
        this.backpack = backpack;
    }

    /**
     * Gets the name of the player.
     *
     * @return the player's name
     */
    public String getname() {
        return name;
    }

    /**
     * Sets the name of the player.
     *
     * @param name the name to set
     */
    public void setname(String name) {
        this.name = name;
    }

    /**
     * Gets the player's life points.
     *
     * @return the player's life points
     */
    public int getLife() {
        return life;
    }

    /**
     * Sets the player's life points.
     *
     * @param life the life points to set
     */
    public void setLife(int life) {
        this.life = life;
    }

    /**
     * Gets the player's power points.
     *
     * @return the player's power points
     */
    public int getPower() {
        return power;
    }

    /**
     * Sets the player's power points.
     *
     * @param power the power points to set
     */
    public void setPower(int power) {
        this.power = power;
    }

    /**
     * Gets the player's backpack.
     *
     * @return the player's backpack
     */
    public ArrayStack<Item> getBackpack() {
        return backpack;
    }

    /**
     * Sets the player's backpack.
     *
     * @param backpack the backpack to set
     */
    public void setBackpack(ArrayStack<Item> backpack) {
        this.backpack = backpack;
    }

    /**
     * Returns a string representation of the player.
     *
     * @return a string with the player's details
     */
    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +
                ", life=" + life +
                ", power=" + power +
                ", backpack=" + backpack +
                '}';
    }
}
