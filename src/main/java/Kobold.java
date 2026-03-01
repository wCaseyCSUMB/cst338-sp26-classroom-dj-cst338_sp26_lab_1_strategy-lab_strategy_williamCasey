import java.util.HashMap;

public class Kobold extends Monster {

    public Kobold(Integer MaxHP, Integer xp, HashMap<String, Integer> items) {
        super(MaxHP, xp, items);
    }

    @Override
    public String toString() {
        return "Kobold has : " + super.toString();
    }
}