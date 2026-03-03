package test.java.game;
import org.junit.jupiter.api.Test;

import main.java.game.Party;

import static org.junit.jupiter.api.Assertions.*;

public class PartyTests {
    void testAddHeroToParty_TC09() {
        Party party = new Party();
        Hero hero = new Hero("Mage", 100, 20);

        party.addHero(hero);

        assertEquals(1, party.getSize());
    }

    void testRemoveHeroFromParty_TC10() {
        Party party = new Party();
        Hero hero = new Hero("Warrior", 100, 20);

        party.addHero(hero);
        party.remove(hero);

        assertEquals(0, party.getSize());
    }
}
