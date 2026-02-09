package Move;

import ru.ifmo.se.pokemon.*;

public final class Confusion extends SpecialMove{
    public Confusion(){
        super(Type.PSYCHIC, 50, 100);
    }
    @Override
    protected void applyOppEffects(Pokemon pokemon){
        Effect eff1 = new Effect();
        eff1.chance(10);
        if (eff1.success()){
            Effect.confuse(pokemon);
        }
    }

    @Override
    protected String describe(){
        return "Смущает противника!";
    }
}
