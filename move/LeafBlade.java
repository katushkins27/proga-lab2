package move;

import ru.ifmo.se.pokemon.*;

public final class LeafBlade extends PhysicalMove {
    public LeafBlade() {
        super(Type.GRASS, 90, 100);
    }

    @Override
    protected double calcCriticalHit(Pokemon att, Pokemon def) {
        if (Math.random() < 0.125) {
            return 2;
        } else {
            return 1;
        }
    }

    @Override
    protected String describe() {
        return "использует Leaf Blade - использует лист как меч, чтобы нанести удар противнику";
    }
}