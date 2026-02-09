package Move;

import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.StatusMove;
import ru.ifmo.se.pokemon.Type;

public final class WillOWisp extends StatusMove {
    public WillOWisp(){
        super(Type.FIRE, 0, 85);
    }
    @Override
    public void applyOppEffects(Pokemon pokemon){
        Effect.burn(pokemon);
    }
    @Override
    protected String describe(){
        return "поджигает противника!";
    }
}
