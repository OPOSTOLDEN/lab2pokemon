package Move;

import ru.ifmo.se.pokemon.*;

import java.util.concurrent.ThreadPoolExecutor;

public final class FocusBlast extends SpecialMove {
    public FocusBlast(){
        super(Type.FIGHTING, 120, 70);
    }
    @Override
    protected void applyOppEffects(Pokemon pokemon){
        Effect eff1 = new Effect();
        eff1.chance(10);
        if (eff1.success()){
            pokemon.setMod(Stat.ATTACK, -1);
        }
    }
    @Override
    protected String describe(){
        return "жёсткая атака вйбом!";
    }
}
