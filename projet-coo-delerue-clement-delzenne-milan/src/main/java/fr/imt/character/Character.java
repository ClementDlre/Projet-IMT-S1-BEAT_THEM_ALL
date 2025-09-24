package fr.imt.character;

import java.util.Arrays;
import java.util.List;

public abstract class Character implements Cloneable {
    String type;
    String name;
    int hp;
    int maxHp;
    int attack;
    int defense;
    int range;
    boolean useSpecialAttack;
    public static List<Character> enemyTypes = Arrays.asList(new Character[]{
            new Bandit(), new Assassin(), new Wizard(), new BanditsLeader(), new Troll(), new Dragon()});

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public boolean getUseSpecialAttack() {
        return useSpecialAttack;
    }

    public void setUseSpecialAttack(boolean useSpecialAttack) {
        this.useSpecialAttack = useSpecialAttack;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void generateName() {

    }

    // heal the character
    public void heal(int hpRestored) {
        if(hp + hpRestored >= maxHp) {
            hp = maxHp;
        } else {
            hp += hpRestored;
        }
    }

    // returns true if the character survived, false if they died
    public boolean takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
        return hp > 0;
    }

    // sets hp to zero so kills the character
    public void kill() {
        hp = 0;
    }

    public void resetStats(){
    }

    // returns true if the character is playable, false if is not playable
    public abstract boolean isPlayer();

    // allows you to clone a character object or an inheriting class
    @Override
    public Character clone() {
        try {
            Character clone = (Character) super.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return "Character{" +
                "type='" + type + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
