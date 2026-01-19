package ToCruz.Logs;

import java.util.ArrayList;
import java.util.List;

public class MovementLog {
    private String building;
    private List<EnemyLog> enemies = new ArrayList<>();
    private List<String> items = new ArrayList<>();
    private int playerLife;

    public MovementLog(String building, int playerLife) {
        this.building = building;
        this.playerLife = playerLife;
    }

    public void addEnemy(String name, int life, int power) {
        this.enemies.add(new EnemyLog(name, life, power));
    }

    public void addItem(String item) {
        this.items.add(item);
    }
}
