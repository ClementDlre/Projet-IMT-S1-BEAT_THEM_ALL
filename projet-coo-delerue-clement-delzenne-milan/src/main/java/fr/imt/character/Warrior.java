package fr.imt.character;

import fr.imt.map.Level;
import fr.imt.utils.Colors;


public class Warrior extends Character implements SpecialAttack{
    public final int baseAttack = 25;

    public Warrior(){
        this.type = "Warrior";
        this.hp = 40;
        this.maxHp = 40;
        this.defense = 4;
        this.attack = 25;
        this.range = 1;
        this.useSpecialAttack=false;
    }

    // provides the original statistics
    @Override
    public void resetStats(){
        setAttack(baseAttack);
    }

    // heal 15 hp, set attack to 40, kill a random ennemy
    @Override
    public void specialAttack(Level level){
        if(!useSpecialAttack){
            System.out.println("Use of the special attack: Rage of the King");
            heal(15);
            setAttack(40);
            level.killRandomEnemy();
            useSpecialAttack=true;
        } else {
            System.out.println("The special attack has already been used");
        }
    }

    @Override
    public void descriptionSpecialAttack() {
        System.out.println(Colors.CYAN+"Rage of the King:\n" +
                "- Heal 15 HP\n" +
                "- Increase attack by 15\n" +
                "- Kill random enemy"+Colors.RESET);
    }

    // return true (it is playable)
    @Override
    public boolean isPlayer() {
        return true;
    }
}
