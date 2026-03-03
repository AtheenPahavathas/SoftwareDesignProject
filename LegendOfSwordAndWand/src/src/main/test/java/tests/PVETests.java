package test.java.game;

import org.junit.jupiter.api.Test;

import main.java.game.PVECampaign;
import main.java.game.Battle.Enemy;
import main.java.game.Battle.Hero;

import static org.junit.jupiter.api.Assertions.*;

public class PVETests {
    
    void testCampaignStart_TC06() {
        PVECampaign campaign = new PVECampaign();
        campaign.startCampaign();

        assertTrue(campaign.isActive());
    }

    void testPlayerVictory_TC07() {
        PVECampaign campaign = new PVECampaign();
        Hero hero = new hero("Knight", 100, 30);
        Enemy enemy = new Enemy("Goblin" 10, 5);

        boolean result = campaign.fight(here, enemy);

        assertTrue(result);

    }

    void testPlayerDefeat_TC08() {
        PVECampaign campaign = new PVECampaign();
        Hero hero = new Hero("Knight", 10, 5);
        Enemy enemy = new Enemy("Dragon", 200, 50); 

        boolean result = campaign.fight(hero, enemy);

        assertFalse(result);
    }
}
