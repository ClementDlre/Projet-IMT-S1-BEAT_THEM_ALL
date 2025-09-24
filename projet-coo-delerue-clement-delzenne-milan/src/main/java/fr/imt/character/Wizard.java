package fr.imt.character;

import java.util.Random;

public class Wizard extends Character{

    public static String[] names = new String[]{"Gandalf", "Sauron", "Mordred", "Rimbaldor", "Bregidor",
            "Kitarion", "Alenor", "Mrikovek", "Cremonar", "Marmenerion F. Ratagovich"};
    public static String[] titles = new String[]{"The Grey", "The Corrupt" , "The Powerful", "HIMSELF",
            "of the Spire", "from the Void", "The Ever Omniscient Sorcerer of the Ancient Evil Tower of Eternal Doom"};

    public Wizard(){
        this.type = "Wizard";
        this.name = this.type;
        this.hp = 20;
        this.maxHp = 20;
        this.defense = 1;
        this.attack = 25;
        this.range = 2;
        this.useSpecialAttack = true;
    }

    // return false (it's not playable)
    @Override
    public boolean isPlayer() {
        return false;
    }

    @Override
    public void generateName() {
        Random rand = new Random();
        int nameRand = rand.nextInt(names.length);
        int titleRand = rand.nextInt(titles.length);
        name = names[nameRand] + " " + titles[titleRand];
    }
}
