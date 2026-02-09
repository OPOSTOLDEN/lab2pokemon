package Pokemon;

import Move.Charm;
import Move.Hypnosis;
import Move.WillOWisp;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Kirlia extends Ralts {
    public Kirlia(String name, int level) {
        super(name, level);

        setType(Type.FAIRY);
        setStats(38,35,35,65,55,50);
        setMove(new WillOWisp(), new Hypnosis(), new Charm());
    }
}


