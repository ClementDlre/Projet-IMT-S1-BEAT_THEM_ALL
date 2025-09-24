package fr.imt.character;

import fr.imt.map.Level;
import fr.imt.utils.Colors;

public class Archer extends Character implements SpecialAttack {
    public Archer(){
        this.type = "Archer";
        this.hp = 25;
        this.maxHp = 25;
        this.defense = 2;
        this.attack = 35;
        this.range = 2;
        this.useSpecialAttack = false;
    }

    // kill all enemies and change the status of the special attack to used
    @Override
    public void specialAttack(Level level){
        if(!useSpecialAttack){
            System.out.println("Use of special attack: king's arrow");
            level.killAllEnemies();
            useSpecialAttack=true;
        } else {
            System.out.println("The special attack is already used");
        }

    }

    @Override
    public void descriptionSpecialAttack() {
        System.out.println(Colors.CYAN + "King's Arrow: \n" +
                "- Kill all enemies in the level" + Colors.RESET);
    }

    // return true if he is a player
    @Override
    public boolean isPlayer() {
        return true;
    }
}
