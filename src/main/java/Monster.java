import java.util.HashMap;

public abstract class Monster {
    private Integer hp;
    private Integer xp = 10;
    private Integer maxHP;
    private HashMap<String, Integer> items;

    public Monster(Integer MaxHP, Integer xp, HashMap<String, Integer> items, Integer hp) {
        this.maxHP = maxHP;
        hp = this.maxHP;
        this.xp = xp;
        this.items = items;
    }

    public Integer getHp() {
        return hp;
    }

    public void setHp(Integer hp) {
        this.hp = hp;
    }

    public Integer getXp() {
        return xp;
    }

    public void setItems(HashMap<String, Integer> items) {
        this.items = items;
    }

    public HashMap<String, Integer> getItems() {
        return items;
    }

    public Integer getMaxHP() {
        return maxHP;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return this + " has : hp=" + hp + "/" + maxHP;
    }
}
