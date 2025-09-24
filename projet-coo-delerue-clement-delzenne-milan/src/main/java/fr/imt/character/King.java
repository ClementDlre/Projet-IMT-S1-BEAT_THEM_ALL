package fr.imt.character;

import fr.imt.map.Level;
import fr.imt.utils.Colors;

public class King extends Character implements SpecialAttack{
    public final int baseDefense = 4;

    public King(){
        this.type = "King";
        this.hp = 75;
        this.maxHp = 75;
        this.defense = 4;
        this.attack = 40;
        this.range = 2;
        this.useSpecialAttack=false;
    }

    // provides the original statistics
    @Override
    public void resetStats(){
        setAttack(baseDefense);
    }

    // heal 30 hp, set defense 5, set attack to 50, debuff ennemies and s
    @Override
    public void specialAttack(Level level){
        if(!useSpecialAttack){
            System.out.println("Use of special attack: Eternal Reign");
            heal(30);
            setAttack(50);
            setDefense(5);
            level.killRandomEnemy();
            level.debuffDefense();
            useSpecialAttack=true;
        } else {
            System.out.println("The special attack has already been used");
        }
    }

    @Override
    public void descriptionSpecialAttack() {
        System.out.println(Colors.CYAN + "Eternal Reign: \n" +
                "- Heal 30 HP\n" +
                "- Increase attack by 10\n" +
                "- Increase defense by 1\n" +
                "- Kill random enemy\n" +
                "- Decrease enemies defense by 2" + Colors.RESET);
    }

    // return true (it is a player)
    @Override
    public boolean isPlayer() {
        return true;
    }
}
