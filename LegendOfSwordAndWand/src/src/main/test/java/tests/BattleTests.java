package test.java.game;

import org.junit.jupiter.api.Test;

import main.java.game.Battle;
import main.java.game.Battle.Enemy;

import static org.junit.jupiter.api.Assertions.*;

public class BattleTests {
    
    void testBasicAttack_TC03(){
        Hero hero = new Hero("Warrior", 100, 20);
        Enemy enemy = new Enemy("Goblin", 80, 5);
        
        Battle battle = new Battle();
        battle.basicAttack(hero, enemy);

        assertEquals(65, enemy.getHP());
    }

    void testSpecialAttackConsumesMana_TC04() {
        Hero hero = new Hero("Mage", 100, 20);
        hero.setMana(50);

        Enemy enemy = new Enemy("Orc", 100, 5); 
        Battle battle = new Battle();

        battle.specialAttack(hero, enemy);

        assertEquals(40, hero.getMana());
    }

    void testEnemyDefeated_TC05() {
        Hero hero = new Hero("Warrior", 100, 100);
        Enemy enemy = new Enemy("Slime", 50, 0);

        Battle battle = new Battle();
        battle.basicAttack(hero, enemy);

        assertTrue(enemy.isDefeated());
    }
}
