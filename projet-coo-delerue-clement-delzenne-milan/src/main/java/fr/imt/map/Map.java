package fr.imt.map;

import fr.imt.character.Character;

import java.util.List;
import java.util.Random;

public class Map {
    String place;
    String name;
    int start;
    int end;
    int distance;
    double enemySpawnProbability;
    double enemyTypeProbability;
    Level currentLevel;

    public Map(String place, String name, int start, int end, int distance, double enemyAmountProbability, double enemyTypeProbability) {
        this.place = place;
        this.name = name;
        this.start = start;
        this.end = end;
        this.distance = distance;
        this.enemySpawnProbability = enemyAmountProbability;
        this.enemyTypeProbability = enemyTypeProbability;
    }

    public Map() {
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStart() {
        return start;
    }

    public void setStart(int start) {
        this.start = start;
    }

    public int getEnd() {
        return end;
    }

    public void setEnd(int end) {
        this.end = end;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public void incrDistance() {
        distance++;
    }

    public double getEnemySpawnProbability() {
        return enemySpawnProbability;
    }

    public void setEnemySpawnProbability(double enemySpawnProbability) {
        this.enemySpawnProbability = enemySpawnProbability;
    }

    public double getEnemyTypeProbability() {
        return enemyTypeProbability;
    }

    public void setEnemyTypeProbability(double enemyTypeProbability) {
        this.enemyTypeProbability = enemyTypeProbability;
    }

    public Level getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(Level currentLevel) {
        this.currentLevel = currentLevel;
    }

    // create a level | create a list with a random number of ennemy based on enemySpawnProbabilty and a random type of ennemies based on enemyTypeProbability
    public void initiateLevel() {
        currentLevel = new Level();
        List<Character> enemyTypes = Character.enemyTypes;
        double d = 0;
        Random rand = new Random();

        while(enemySpawnProbability > d) {
            int enemyType = rand.nextInt((int) (enemyTypes.size() * enemyTypeProbability));
            currentLevel.addEnemy(enemyTypes.get(enemyType).clone());
            d = Math.random();
        };
    }

    // kill an enemy
    public void killEnemy(Character target) {
        currentLevel.killEnemy(target);
    }

    @Override
    public String toString() {
        return "Map{" +
                "place='" + place + '\'' +
                ", name='" + name + '\'' +
                ", start=" + start +
                ", end=" + end +
                ", distance=" + distance +
                ", enemySpawnProbability=" + enemySpawnProbability +
                ", enemyTypeProbability=" + enemyTypeProbability +
                '}';
    }
}
