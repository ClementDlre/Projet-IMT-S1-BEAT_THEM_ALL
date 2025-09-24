package fr.imt.character;

import java.util.Random;

public class BanditsLeader extends Character{

    public static String[] names = new String[]{"Gregory the Giant", "Small Feet Dimitri", "Dirty Dylan",
            "Rémi Culcrasseux", "Stinky Sebastian", "Fasthands Frederic"};

    public BanditsLeader(){
        this.type = "Bandits Leader";
        this.name = this.type;
        this.hp = 40;
        this.maxHp = 40;
        this.defense = 4;
        this.attack = 15;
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
        name = names[nameRand];
    }
}
