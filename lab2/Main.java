package lab2;

import ru.ifmo.se.pokemon.*;
import pokemon.*;
import move.*;


public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();
        b.addAlly(new Farfetchd("Farfetchd", 55));
        b.addAlly(new Glalie("Glalie", 61));
        b.addAlly(new Shiftry("Shiftry", 1));

        b.addFoe(new Snorunt("Snorunt", 55));
        b.addFoe(new Seedot("Seedot", 1));
        b.addFoe(new Nuzleaf("Nuzleaf", 57));

        b.go();
        }
}
