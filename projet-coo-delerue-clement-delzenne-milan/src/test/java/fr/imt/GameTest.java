package fr.imt;

import fr.imt.character.*;
import fr.imt.map.Level;
import fr.imt.map.Map;
import fr.imt.utils.Json;
import org.junit.Test;

import static fr.imt.Game.map;
import static org.assertj.core.api.Assertions.assertThat;

public class GameTest {

    @Test
    public void attackTest() {
        map.setCurrentLevel(new Level());
        Bandit bandit = new Bandit();
        Dragon dragon = new Dragon();
        map.getCurrentLevel().addEnemy(bandit);
        map.getCurrentLevel().addEnemy(dragon);
        Archer hero = new Archer();
        hero.setName("Super Test Hero");

        Game.attack(hero, bandit);
        assertThat(bandit.isAlive()).isFalse();
        assertThat(map.getCurrentLevel().enemies).doesNotContain(bandit);

        Game.attack(hero, dragon);
        assertThat(dragon.isAlive()).isTrue();
        assertThat(map.getCurrentLevel().enemies).contains(dragon);
    }

    @Test
    public void archerSpecialMoveTest() {
        map.setCurrentLevel(new Level());

        Troll troll = new Troll();
        map.getCurrentLevel().addEnemy(troll);
        Dragon dragon1 = new Dragon();
        map.getCurrentLevel().addEnemy(dragon1);
        Dragon dragon2 = new Dragon();
        map.getCurrentLevel().addEnemy(dragon2);
        assertThat(map.getCurrentLevel().hasEnemies()).isTrue();

        Archer hero = new Archer();
        hero.setName("Archer Test");
        hero.specialAttack(map.getCurrentLevel());
        assertThat(map.getCurrentLevel().hasEnemies()).isFalse();
    }

    @Test
    public void createHeroTest() {
        assertThat(Game.createHero(Archer.class)).isInstanceOf(Archer.class);
        assertThat(Game.createHero(Knight.class)).isInstanceOf(Knight.class);
        assertThat(Game.createHero(Warrior.class)).isInstanceOf(Warrior.class);
        assertThat(Game.createHero(Tank.class)).isInstanceOf(Tank.class);
        assertThat(Game.createHero(King.class)).isInstanceOf(King.class);
    }

    @Test
    public void getMapFromJsonTest() {
        Map jsonMap = Json.getMapFromJson(1);
        assert jsonMap != null;
        assertThat(jsonMap.getPlace()).isEqualTo("Forest");

        Map jsonMapNull = Json.getMapFromJson(7);
        assert jsonMapNull == null;
    }

    @Test
    public void defeatTest() {
        map.setCurrentLevel(new Level());

        Archer hero = new Archer();
        hero.setName("Super Test Hero");
        Dragon dragon = new Dragon();
        map.getCurrentLevel().addEnemy(dragon);
        Game.attack(dragon, hero);
        assertThat(hero.isAlive()).isFalse();

        Game.handleVictory();
        assertThat(Game.hasWon()).isFalse();
    }
}