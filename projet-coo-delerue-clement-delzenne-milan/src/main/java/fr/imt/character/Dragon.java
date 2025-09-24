package fr.imt.character;

import java.util.Random;

public class Dragon extends Character{

    public static String[] names = new String[]{"Pirviss", "Nerryd", "Uzeis", "Jighiet", "Zylzrairth", "Qeindrei", "Aorias"};
    public static String[] titles = new String[]{"The Squeeler", "Lord of Fire", "The Eternal", "The Bright",
            "Champion of the Sky", "The Dark One", "Serpent of the Abyss"};

    public Dragon(){
        this.type = "Dragon";
        this.name = "";
        this.hp = 100;
        this.maxHp = 100;
        this.defense = 5;
        this.attack = 60;
        this.range = 3;
        this.useSpecialAttack = true;
    }

    // generate a dragon's name
    @Override
    public void generateName() {
        Random rand = new Random();
        int nameRand = rand.nextInt(names.length);
        int titleRand = rand.nextInt(titles.length);
        name = names[nameRand] + ", " + titles[titleRand];
    }

    // return false (it is not a player)
    @Override
    public boolean isPlayer() {
        return false;
    }
}
