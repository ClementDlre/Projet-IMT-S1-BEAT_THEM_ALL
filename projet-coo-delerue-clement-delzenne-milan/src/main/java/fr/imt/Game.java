package fr.imt;

import fr.imt.character.*;
import fr.imt.character.Character;
import fr.imt.map.LevelChoice;
import fr.imt.map.Map;
import fr.imt.utils.Colors;
import fr.imt.utils.CustomLogger;
import fr.imt.utils.Json;
import fr.imt.utils.Number;

import java.util.logging.Level;
import java.util.logging.Logger;

import java.util.*;

public class Game {

    static Map map = new Map();
    private static Logger logger = CustomLogger.createLogger();
    private static Boolean hasWon = null;

    // returns the number of damage inflicted
    //performs a calculation based on the attacker's attack and the defender's defense
    public static int ratio(Character attacker, Character target){
        double rto;
        rto = attacker.getAttack()-((target.getDefense()/10.0)*attacker.getAttack());
        return (int) Math.round(rto);
    }

    // returns true if the character survived, false if they died
    public static boolean attack(Character attacker, Character target) {
        System.out.println(attacker.getName() + " attacked " + target.getName() + "!");
        int damage = ratio(attacker,target);

        boolean survived = target.takeDamage(damage);
        System.out.println("It dealt " + Colors.RED + damage + Colors.RESET + " damage!");

        logger.log(Level.INFO, attacker.getName() + " attacked " + target.getName() + " and did " + damage + " damage. " + target.getName() + "'s hp is " + target.getHp());

        if(!survived) {
            System.out.println(target.getName() + Colors.RED + " died!" + Colors.RESET);
            if(target.isPlayer()) {
                hasWon = false;
                System.out.println(Colors.RED + "Oh no!" + Colors.RESET);
            }
            map.killEnemy(target);

            logger.log(Level.INFO, target.getName() + " died");

            return false;
        }
        logger.log(Level.INFO, target.getName() + " survives");
        return true;
    }

    // returns the number of attacks the player can perform
    public static int attackNumber(){
        Random rand = new Random();
        int attackNumber = 1 + rand.nextInt(5);

        logger.log(Level.INFO,  "The player attacks " + attackNumber + " times");

        return attackNumber;
    }

    // returns the list of characters sorted in descending order based on range
    public static List<Character> getPriorityList(Character h, Map map){
        List<Character> priorityList = new ArrayList<>();
        priorityList.add(h);
        priorityList.addAll(map.getCurrentLevel().enemies);
        priorityList.sort(Comparator.comparingInt(Character::getRange).reversed().thenComparing((Character c) -> !c.isPlayer()));

        logger.log(Level.INFO,  "The order of attack is as follows: " + priorityList);

        return priorityList;
    }

    // returns the chosen enemy to attack
    private static Character chooseEnemy() {
        Scanner sc = new Scanner(System.in);
        map.getCurrentLevel().displayAllEnemies();
        String input;

        do {
            System.out.println("Choose the enemy you want to attack: ");
            input = sc.next();
        } while (!Number.isInteger(input)
                || !Number.isBetween(Integer.parseInt(input), 1, map.getCurrentLevel().enemies.size()));
        Character c = map.getCurrentLevel().enemies.get(Integer.parseInt(input) - 1);
        logger.log(Level.INFO,  "Player chose to attack " + c.getName());
        return c;
    }

    // returns the choice made between Attack or Special Attack
    private static int chooseAction() {
        System.out.println(ActionChoice.ATTACK + ". Attack \n"
                + ActionChoice.SPECIAL_MOVE + ". Special Move");
        Scanner sc = new Scanner(System.in);
        String choice = sc.next();

        while (!Number.isInteger(choice)
                || (Integer.parseInt(choice) != ActionChoice.ATTACK
                && Integer.parseInt(choice) != ActionChoice.SPECIAL_MOVE)) {
            System.out.println("Please select a correct value\n" + ActionChoice.ATTACK
                            + ". Attack \n" + ActionChoice.SPECIAL_MOVE + ". Special Move");
            choice = sc.next();
        }
        switch (Integer.parseInt(choice)){
            case ActionChoice.ATTACK -> logger.log(Level.INFO,  "Player chose to attack");
            case ActionChoice.SPECIAL_MOVE -> logger.log(Level.INFO,  "Player chose to use his special move");
        }

        return Integer.parseInt(choice);
    }

    // the player attacks an enemy he chooses each attack turn as long as the number of attacks between 1 and 5 is not reached
    private static void playerAttack(Character hero) {
        int attackNumber = attackNumber();
        System.out.println("Number of attack: " + attackNumber + "\n");

        int counter = 0;

        while (counter != attackNumber && map.getCurrentLevel().hasEnemies()) {
            Character enemy = chooseEnemy();
            attack(hero, enemy);
            counter++;
        }
    }

    // attack of the player and enemies turn by turn based on the priority list
    private static <T extends Character & SpecialAttack> void turnCycle(T hero) {
        List<Character> priorityList = getPriorityList(hero, map);

        for(Character c: priorityList){
            if (c.isAlive()) {
                if(!c.isPlayer() && hero.isAlive()){
                    attack(c, hero);
                } else if (c.isPlayer()) {
                    int choice = chooseAction();

                    if (choice == ActionChoice.ATTACK && map.getCurrentLevel().hasEnemies()){
                        playerAttack(hero);
                    } else if (choice == ActionChoice.SPECIAL_MOVE) {
                        hero.specialAttack(map.getCurrentLevel());
                        if(map.getCurrentLevel().hasEnemies()){
                            playerAttack(hero);
                        }
                    }
                }
            }
        }
    }

    private static void welcomeMessage() {
        System.out.println("Welcome, hero!\n");
        System.out.println("Prepare to embark on an adventure where wonder meets danger!");
        System.out.println("You best be prepared, for you will meet all kinds of foes.");
        System.out.println("Now is the time to prove your worth!");
        System.out.println("But first...\n");
    }

    private static void firstLevel() {
        System.out.println("You arrived at " + map.getPlace() + " - " + map.getName() + "\n");
    }

    // returns the name chosen by the player
    private static String chooseName() {
        Scanner sc = new Scanner(System.in);
        System.out.println("What is your name?");
        System.out.print("My name: ");
        return sc.nextLine();
    }

    // returns the hero chooses
    private static <T extends Character & SpecialAttack> T chooseHero() {
        System.out.println("What kind of hero are you?\n"
                + ClassChoice.ARCHER + ". Archer\n"
                + ClassChoice.KNIGHT + ". Knight\n"
                + ClassChoice.WARRIOR + ". Warrior\n"
                + ClassChoice.TANK + ". Tank\n"
                + ClassChoice.KING + ". King\n");
        System.out.print("My choice: ");

        Scanner sc = new Scanner(System.in);
        String choice = sc.next();

        while (!Number.isInteger(choice)
                || !Number.isBetween(Integer.parseInt(choice), 1, ClassChoice.KING)) {
            System.out.println("Please select a correct value");
            System.out.print("My choice: ");
            choice = sc.next();
        }

        return switch (Integer.parseInt(choice)) {
            case ClassChoice.ARCHER -> createHero((Class<T>) Archer.class);
            case ClassChoice.KNIGHT -> createHero((Class<T>) Knight.class);
            case ClassChoice.WARRIOR -> createHero((Class<T>) Warrior.class);
            case ClassChoice.TANK -> createHero((Class<T>) Tank.class);
            case ClassChoice.KING -> createHero((Class<T>) King.class);
            default -> createHero((Class<T>) Archer.class); // Default case
        };
    }

    // returns the object of our selected hero
    public static <T extends Character & SpecialAttack> T createHero(Class<T> classChoice) {
        try {
            logger.log(Level.INFO,  "Player chooses the hero: " + classChoice.getName());
            return classChoice.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new IllegalArgumentException(classChoice.getName() + " is not a valid hero class", e);
        }
    }

    // returns the number of the selected map
    private static int chooseMap() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Where do you want to go?\n"
                + LevelChoice.FOREST + ". " + Colors.GREEN + "Forest\n" + Colors.RESET +
                + LevelChoice.CASTLE + ". " + Colors.BLUE + "Castle\n" + Colors.RESET +
                + LevelChoice.BRIDGE + ". " + Colors.WHITE + "Mountain\n" + Colors.RESET +
                + LevelChoice.VOLCANO + ". " + Colors.PURPLE + "Volcano\n" + Colors.RESET +
                + LevelChoice.HELL + ". " + Colors.RED + "Hell\n" + Colors.RESET );
        System.out.print("My choice: ");
        String choice = sc.next();

        while (!Number.isInteger(choice)
                || !Number.isBetween(Integer.parseInt(choice), 1, LevelChoice.HELL)) {
            System.out.println("Please select a correct value");
            System.out.print("My choice: ");
            choice = sc.next();
        }

        switch (Integer.parseInt(choice)){
            case LevelChoice.FOREST -> logger.log(Level.INFO,  "The map chosen is 'Forest'");
            case LevelChoice.CASTLE -> logger.log(Level.INFO,  "The map chosen is 'Castle'");
            case LevelChoice.BRIDGE -> logger.log(Level.INFO,  "The map chosen is 'Bridge'");
            case LevelChoice.VOLCANO -> logger.log(Level.INFO,  "The map chosen is 'Volcano'");
            case LevelChoice.HELL -> logger.log(Level.INFO,  "The map chosen is 'Hell'");
        }

        return Integer.parseInt(choice);
    }

    static void handleVictory() {
        if (hasWon == null) hasWon = true;
    }

    static void handleEndOfGame() {
        hasWon = null;
    }

    // returns true if player win
    public static boolean hasWon() {
        if (hasWon == null) return false;
        return hasWon;
    }

    // main method allowing to create the game bringing together the previous methods
    public static <T extends Character & SpecialAttack> void play() throws InterruptedException {
        logger.log(Level.INFO, "Beginning");
        welcomeMessage();
        String name = chooseName();
        System.out.println("\nI see. Welcome, " + name + "!\n");
        T hero = chooseHero();
        hero.setName(name);
        System.out.println();
        int mapChoice = chooseMap();
        map = Json.getMapFromJson(mapChoice);

        while (map.getDistance() <= map.getEnd() && hero.isAlive()) {
            map.initiateLevel();
            logger.log(Level.INFO, "New Level");
            if (map.getDistance() == map.getStart()) {
                firstLevel();
            } else {
                System.out.println(Colors.GREEN + "New level!\n" + Colors.RESET);
            }
            System.out.println(Colors.RED + "Current level: " + map.getDistance() + " ; Last level: " + map.getEnd() + Colors.RESET + "\n");

            while (map.getCurrentLevel().hasEnemies() && hero.isAlive()) {
                map.getCurrentLevel().displayHero(hero);
                map.getCurrentLevel().displayAllEnemies();
                turnCycle(hero);
            }
            System.out.println(Colors.YELLOW + "Level finished!" + Colors.RESET);
            map.incrDistance();
        }

        handleVictory();
        logger.log(Level.INFO, "End");
        if (hasWon) {
            System.out.println("You won!");
            logger.log(Level.INFO, "The player won");
        } else {
            System.out.println("You lost!");
            logger.log(Level.INFO, "The player lost");
        }
        handleEndOfGame();
    }

}
