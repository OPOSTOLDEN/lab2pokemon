package Move;

import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.StatusMove;
import ru.ifmo.se.pokemon.Type;

public final class Hypnosis extends StatusMove {
    public Hypnosis(){
        super(Type.PSYCHIC, 0, 60);
    }
    @Override
    public void applyOppEffects(Pokemon pokemon){
        Effect.sleep(pokemon);
    }
    @Override
    protected String describe(){
        return "Гипнотизирует противника!";
    }
}
