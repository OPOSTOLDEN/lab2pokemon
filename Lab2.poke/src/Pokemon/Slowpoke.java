package Pokemon;

import Move.Confusion;
import Move.HealPulse;
import Move.ZenHeadbutt;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Slowpoke extends Pokemon {
    public Slowpoke(String name, int level) {
        super(name,level);

        setType(Type.WATER);
        setStats(90,65,65,40,40,15);
        setMove(new Confusion(), new ZenHeadbutt(), new HealPulse());
    }
}
