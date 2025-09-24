package fr.imt.character;

import fr.imt.map.Level;
import fr.imt.utils.Colors;

public class Tank extends Character implements SpecialAttack{
    public final int baseDefense = 4;

    public Tank(){
        this.type = "Tank";
        this.name = this.type;
        this.hp = 60;
        this.maxHp = 60;
        this.defense = 4;
        this.attack = 15;
        this.range = 1;
        this.useSpecialAttack = false;
    }

    // provides the original statistics
    @Override
    public void resetStats(){
        setAttack(baseDefense);
    }

    // set defense to 8
    @Override
    public void specialAttack(Level level){
        if(!useSpecialAttack){
            System.out.println("Use of special attack: King's Shield");
            setDefense(8);
            useSpecialAttack=true;
        } else {
            System.out.println("The special attack has already been used");
        }

    }

    @Override
    public void descriptionSpecialAttack() {
        System.out.println(Colors.CYAN + "King's Shield: \n" +
                "- Increase defense by 8" + Colors.RESET);
    }

    // return true (it is a player)
    @Override
    public boolean isPlayer() {
        return true;
    }
}
