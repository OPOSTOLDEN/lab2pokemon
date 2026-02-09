package Move;

import ru.ifmo.se.pokemon.*;

public final class Swagger extends StatusMove {
    public Swagger(){
        super(Type.NORMAL, 0, 100);
    }
    @Override
    protected void applyOppEffects (Pokemon pokemon){
        Effect.confuse(pokemon);
        pokemon.setMod(Stat.ATTACK, 2);
    }
    @Override
    protected String describe(){
        return "накладывает на противника эффект расстеренности и увеличивает атаку на 2 ступени!";
    }
}
