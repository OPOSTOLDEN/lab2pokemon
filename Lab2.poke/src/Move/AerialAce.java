package Move;

import ru.ifmo.se.pokemon.PhysicalMove;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public final class AerialAce extends PhysicalMove {
    public AerialAce(){
        super(Type.PSYCHIC, 60, 100);
    }
    @Override
    protected boolean checkAccuracy(Pokemon var1, Pokemon var2){
        return true;
    }
    @Override
    protected final String describe(){
        return "Совершает скоростную атаку!";
    }
}
