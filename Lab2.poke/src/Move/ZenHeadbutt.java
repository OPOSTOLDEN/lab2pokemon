package Move;

import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.PhysicalMove;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public final class ZenHeadbutt extends PhysicalMove {
    public ZenHeadbutt(){
        super(Type.PSYCHIC, 80, 90);
    }
    @Override
    protected void applyOppEffects(Pokemon pokemon){
        Effect eff1 = new Effect();
        eff1.chance(20);
        if (eff1.success()){
            Effect.flinch(pokemon);
        }
    }
    @Override
    protected String describe(){
        return "на жёстком вайбе бьёт противника!";
    }
}
