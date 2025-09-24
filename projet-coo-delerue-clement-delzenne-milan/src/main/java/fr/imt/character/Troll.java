package fr.imt.character;

import java.util.Random;

public class Troll extends Character{

    public static String[] names = new String[]{"Glorb", "Rifiki", "Mondred", "Clarisse", "Shoclok", "Kronch", "Blorg", "Optimus"};

    public Troll(){
        this.type = "Troll";
        this.name = this.type;
        this.hp = 80;
        this.maxHp = 80;
        this.defense = 3;
        this.attack = 8;
        this.range = 1;
        this.useSpecialAttack = true;
    }

    // return false (it is not playable)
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