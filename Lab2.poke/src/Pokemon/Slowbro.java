package Pokemon;

import Move.Confusion;
import Move.FocusBlast;
import Move.HealPulse;
import Move.ZenHeadbutt;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public final class Slowbro extends Slowpoke {
    public Slowbro(String name, int level) {
        super(name, level);

        setType(Type.WATER);
        setStats(95,75,110,100,80,30);
        setMove(new Confusion(), new ZenHeadbutt(),new HealPulse(), new FocusBlast()
        );
    }
}
