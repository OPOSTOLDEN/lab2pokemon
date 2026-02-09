package Move;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Stat;
import ru.ifmo.se.pokemon.StatusMove;
import ru.ifmo.se.pokemon.Type;

public final class HealPulse extends StatusMove {
    public HealPulse(){
        super(Type.PSYCHIC, 0, 100);
    }
    @Override
    protected void applySelfEffects(Pokemon pokemon) {
        double maxHp = pokemon.getStat(Stat.HP);
        double curHp = pokemon.getHP();
        double heal = maxHp * 0.5;
        if (maxHp < curHp + heal) {
            pokemon.setMod(Stat.HP, (int) (curHp + heal));
        } else {
            pokemon.setMod(Stat.HP, (int) maxHp);
        }
    }
    @Override
    protected boolean checkAccuracy(Pokemon var1, Pokemon var2){
        return true;
    }
    @Override
    protected String describe(){
        return "Жёстко расчиливается.... swaggg yeah!";
    }
}
