package Pokemon;

import Move.AerialAce;
import Move.MagicalLeaf;
import Move.QuickAttack;
import Move.Swagger;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public final class Virizion extends Pokemon {
    public Virizion(String name, int level) {
        super(name,level);
        setType(Type.GRASS, Type.FIGHTING);
        setStats(91,90,72,90,129,108);
        setMove( new MagicalLeaf(), new AerialAce(), new Swagger(), new QuickAttack());
    }
}
