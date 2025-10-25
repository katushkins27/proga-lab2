package pokemon;
import move.*;
import ru.ifmo.se.pokemon.*;

public final class Farfetchd extends Pokemon {
    public Farfetchd(String name, int level) {
        super(name, level);
        setType(Type.NORMAL, Type.FLYING);
        setStats(52, 90, 55, 58, 62, 60);

        this.addMove(new QuickAttack());
        this.addMove(new SandAttack());
        this.addMove(new WorkUp());
        this.addMove(new LeafBlade());
    }
}
