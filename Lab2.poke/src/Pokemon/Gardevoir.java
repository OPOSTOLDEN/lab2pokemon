package Pokemon;

import Move.Charm;
import Move.DrainingKiss;
import Move.Hypnosis;
import Move.WillOWisp;
import ru.ifmo.se.pokemon.Type;

public final class Gardevoir extends Kirlia {
    public Gardevoir(String name, int level) {
        super(name, level);

        setType(Type.FAIRY);
        setStats(68,65,65,125,115,80);
        setMove(new WillOWisp(), new Hypnosis(), new Charm(), new DrainingKiss());
    }
}
