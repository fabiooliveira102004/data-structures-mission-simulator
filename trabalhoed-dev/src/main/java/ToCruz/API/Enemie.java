package ToCruz.API;

/**
 * Represents an enemy in a mission simulation.
 * Each enemy has a name, attack power, and life points.
 */
public class Enemie implements EnemieADT {
    private String name;
    private int power;
    private int life;

    /**
     * Constructs an enemy with the specified attributes.
     *
     * @param name  the name of the enemy
     * @param power the attack power of the enemy
     * @param life  the life points of the enemy
     */
    public Enemie(String name, int power, int life) {
        this.name = name;
        this.power = power;
        this.life = life;
    }

    /**
     * Gets the name of the enemy.
     *
     * @return the name of the enemy
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the enemy.
     *
     * @param name the new name of the enemy
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the attack power of the enemy.
     *
     * @return the attack power of the enemy
     */
    public int getPower() {
        return power;
    }

    /**
     * Sets the attack power of the enemy.
     *
     * @param power the new attack power of the enemy
     */
    public void setPower(int power) {
        this.power = power;
    }

    /**
     * Gets the life points of the enemy.
     *
     * @return the life points of the enemy
     */
    public int getLife() {
        return life;
    }

    /**
     * Sets the life points of the enemy.
     *
     * @param life the new life points of the enemy
     */
    public void setLife(int life) {
        this.life = life;
    }

    /**
     * Reduces the life points of the enemy by a specified amount of damage.
     *
     * @param damage the amount of damage to apply
     */
    public void receiveDamage(int damage) {
        this.life -= damage;
    }

    /**
     * Returns a string representation of the enemy.
     *
     * @return a string with the enemy's details
     */
    @Override
    public String toString() {
        return "Inimigos{" +
                "name='" + name + '\'' +
                ", power=" + power +
                ", life=" + life +
                '}';
    }
}
