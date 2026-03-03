package test.java.game;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class InnTests {
    void testRestingRestoreHP_TC12() {
        Hero hero = new Hero("Warrior", 100, 20);
        hero.setHP(50);

        Inn inn = new Inn();
        inn.rest(hero);

        assertEquals(100, hero.getHP());
    }
}
