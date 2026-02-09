package Pokemon;

import Move.Hypnosis;
import Move.WillOWisp;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Ralts extends Pokemon {
    public Ralts (String name, int level) {
        super(name,level);

        setType(Type.FAIRY);
        setStats(28,25,25,45,35,40);
        setMove(new WillOWisp(), new Hypnosis());
    }

}
