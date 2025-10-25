package move;

import ru.ifmo.se.pokemon.*;

public final class QuickAttack extends PhysicalMove {
    public QuickAttack() {
        super(Type.NORMAL, 40, 100, 30, 1);
    }

    @Override
    protected String describe() {
        return "использует Quick Attack - с бешенной скоростью атакует противника";
    }
}