package pokemon;
import move.*;
import ru.ifmo.se.pokemon.*;

public final class Glalie extends Snorunt {
    public Glalie(String name, int level) {
        super(name, level);
        setType(Type.ICE);
        setStats(80, 80, 80, 80, 80, 80);

        addMove(new Rest());
        addMove(new Bite());
        addMove(new Crunch());
        addMove(new DarkPulse());
    }
}
