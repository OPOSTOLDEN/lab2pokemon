package Move;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Stat;
import ru.ifmo.se.pokemon.Type;

public final class DrainingKiss extends SpecialMove {
    public DrainingKiss(){
        super(Type.FAIRY, 50, 100);
    }
    @Override
    public void applyOppEffects(Pokemon pokemon){
        double maxHp = pokemon.getStat(Stat.HP);
        double curHp = pokemon.getHP();
        double heal = pokemon.getStat(Stat.ATTACK);
        if (maxHp<curHp+heal) {
            pokemon.setMod(Stat.HP, (int) (curHp+heal));
        }
        else {
            pokemon.setMod(Stat.HP, (int) maxHp);
    }
    }
    @Override
    public String describe(){
        return "Высасывает жизнь поцелум!";
    }
}
