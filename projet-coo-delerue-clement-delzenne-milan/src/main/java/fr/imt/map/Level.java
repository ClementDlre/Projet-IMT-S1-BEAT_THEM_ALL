package fr.imt.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import fr.imt.character.Character;
import fr.imt.character.SpecialAttack;
import fr.imt.utils.Colors;

public class Level {
    public List<Character> enemies;

    public Level(){
        enemies = new ArrayList<Character>();
    }

    // adds an enemy to the level
    public void addEnemy(Character enemy){
        enemy.generateName();
        enemies.add(enemy);
    }

    // kill an enemy and remove it from the level (from the level's enemies list)
    public void killEnemy(Character enemy){
        enemy.kill();
        enemies.remove(enemy);
    }

    // kill all enemies in the level (remove all enemies from the list)
    public void killAllEnemies(){
        for (Character c: enemies) c.kill();
        enemies.clear();
    }

    // kill an enemy in the level randomly
    public void killRandomEnemy(){
        Random random = new Random();
        int index;
        index=random.nextInt(enemies.size());
        killEnemy(enemies.get(index));
    }

    // returns true if the level contains enemies, false if it does not contain any
    public boolean hasEnemies() {
        return !enemies.isEmpty();
    }

    public void displayEnemy(Character c){
        System.out.println(Colors.RED + c.getType() + " - " + c.getName() + Colors.RESET + "\n\n"
                + Colors.GREEN + "HP: " + c.getHp() + Colors.RESET + "\n"
                + Colors.PURPLE + "Attack: " + c.getAttack() + Colors.RESET + "\n"
                + Colors.YELLOW + "Defense: " + c.getDefense() + Colors.RESET + "\n"
                + "+------------------------+");
    }

    // displays all enemies in the level
    public void displayAllEnemies(){
        for(Character e: enemies){
            displayEnemy(e);
        }
    }

    public <T extends Character & SpecialAttack> void displayHero(T hero){
        System.out.println(hero.getType() + " - " + hero.getName() + "\n\n"
                + Colors.GREEN + "HP: " + hero.getHp() + Colors.RESET + "\n"
                + Colors.PURPLE + "Attack: " + hero.getAttack() + Colors.RESET + "\n"
                + Colors.YELLOW + "Defense: " + hero.getDefense() + Colors.RESET);
        hero.descriptionSpecialAttack();
        System.out.println("+------------------------+");
    }

    // lowers enemy defense by 2
    public void debuffDefense(){
        for(Character e: enemies){
            if (e.getDefense()<=2){
                e.setDefense(0);
            } else {
                e.setDefense(e.getDefense()-2);
            }
        }
    }


}
