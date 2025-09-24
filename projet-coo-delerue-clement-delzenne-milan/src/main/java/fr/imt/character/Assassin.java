package fr.imt.character;

import java.util.Random;

public class Assassin extends Character {

    public static String[] names = new String[]{"Fernand", "Viktor", "Mirion", "Garmek", "Primabor", "Svalyn", "Stryx"};
    public static String[] titles = new String[]{"The Sneaky", "The Swift", "The Shadow", "The Sinister", "The Stranded",
            "The Shrouded", "The Sleek"};

    public Assassin(){
        this.type = "Assassin";
        this.name = this.type;
        this.hp = 15;
        this.maxHp = 15;
        this.defense = 1;
        this.attack = 20;
        this.range = 1;
        this.useSpecialAttack = true;
    }

    // return false (it is not a player)
    @Override
    public boolean isPlayer() {
        return false;
    }

    @Override
    public void generateName() {
        Random rand = new Random();
        int nameRand = rand.nextInt(names.length);
        int titleRand = rand.nextInt(titles.length);
        name = names[nameRand] + ", " + titles[titleRand];
    }
}
