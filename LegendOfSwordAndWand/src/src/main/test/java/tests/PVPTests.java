package test.java.game;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PVPTests {
    void testPvPBattle)TC11() {
        Player player1 = new Player("Alice");
        Player player2 = new Player("Bob");

        Hero hero1 = new Hero("Knight", 100, 30);
        Hero hero2 = new Hero("Mage", 80, 20);

        PvPSystem pvp = new PvPSystem();

        Player winner = pvp.battle(player1, hero1, player2, hero2);

        assertNotNull(winner);

    }
}
