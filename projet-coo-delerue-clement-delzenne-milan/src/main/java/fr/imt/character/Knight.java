package fr.imt.character;

import fr.imt.map.Level;
import fr.imt.utils.Colors;

public class Knight extends Character implements SpecialAttack{
    public final int baseRange = 1;

    public Knight(){
        this.type = "Knight";
        this.hp = 50;
        this.maxHp = 50;
        this.defense =3;
        this.attack = 30;
        this.range = 1;
        this.useSpecialAttack=false;
    }

    // provides the original statistics
    @Override
    public void resetStats(){
        setAttack(baseRange);
    }

    // heal all hp, set range to 2
    @Override
    public void specialAttack(Level level){
        if(!useSpecialAttack){
            System.out.println("Use of the special attack: Blessing of the King");
            heal(maxHp);
            setRange(2);
            useSpecialAttack=true;
        } else {
            System.out.println("The special attack has already been used");
        }

    }

    @Override
    public void descriptionSpecialAttack() {
        System.out.println(Colors.CYAN + "Blessing of the King:\n" +
                "- Heal all HP\n" +
                "- Increase range by 1" + Colors.RESET);
    }

    // return true (it is a player)
    @Override
    public boolean isPlayer() {
        return true;
    }
}
