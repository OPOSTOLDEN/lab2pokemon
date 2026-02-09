import Pokemon.*;
import ru.ifmo.se.pokemon.*;

public class Battle {
    public static void main(String[] args) {
        ru.ifmo.se.pokemon.Battle battle = new ru.ifmo.se.pokemon.Battle();

        Pokemon gardevoir = new Gardevoir("poki", 13);
        Pokemon kirlia = new Kirlia("poki", 40);
        Pokemon ralts = new Ralts("poki", 55);
        Pokemon slowbro = new Slowbro("poki", 65);
        Pokemon slowpoke = new Slowpoke("poki", 30);
        Pokemon virizion = new Virizion("poki", 60);

        battle.addFoe(gardevoir);
        battle.addFoe(slowbro);
        battle.addFoe(kirlia);

        battle.addAlly(virizion);
        battle.addAlly(slowpoke);
        battle.addAlly(ralts);

        battle.go();

    }
}