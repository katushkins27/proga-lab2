package pokemon;
import move.*;
import ru.ifmo.se.pokemon.*;

public final class Shiftry extends Nuzleaf {
    public Shiftry(String name, int level) {
        super(name, level);
        setType(Type.GRASS, Type.DARK);
        setStats(90, 100, 60, 90, 60, 80);

        addMove(new Swagger());
        addMove(new EnergyBall());
        addMove(new LeafBlade());
        addMove(new Rest());
    }
}