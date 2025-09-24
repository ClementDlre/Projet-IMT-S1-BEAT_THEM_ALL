package fr.imt.character;

import java.util.Random;

public class Bandit extends Character {

    public static String[] names = new String[]{"Philip", "Romo", "Jean", "Kevin", "Balthazar",
            "Cédric", "Jordan", "Titouan"};

    public Bandit() {
        this.type = "Bandit";
        this.name = this.type;
        this.hp = 20;
        this.maxHp = 20;
        this.defense = 2;
        this.attack = 10;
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