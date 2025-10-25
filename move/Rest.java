package move;

import ru.ifmo.se.pokemon.*;

public final class Rest extends StatusMove {
    public Rest() {
        super(Type.PSYCHIC, 0, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        Effect sleep = new Effect().turns(2).condition(Status.SLEEP);
        p.setCondition(sleep);
        p.restore();
    }

    @Override
    protected String describe() {
        return "использует Rest - засыпает на 2 хода, полностью восстанавливая здоровье";
    }
}
