import java.util.HashMap;

public class Imp extends Monster {

    public Imp(Integer MaxHP, Integer xp, HashMap<String, Integer> items) {
        super(MaxHP, xp, items);
    }

    @Override
    public String toString() {
        return "Imp has : " + super.toString();
    }
}
