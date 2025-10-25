package pokemon;
import move.*;
import ru.ifmo.se.pokemon.*;

public class Snorunt extends Pokemon {
    public Snorunt(String name, int level) {
        super(name, level);
        setType(Type.ICE);
        setStats(50, 50, 50, 50, 50, 50);

        addMove(new Rest());
        addMove(new Bite());
        addMove(new Crunch());
    }
}