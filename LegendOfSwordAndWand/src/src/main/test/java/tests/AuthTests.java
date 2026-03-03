package test.java.auth;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AuthTests {
    void testValidLogin_TC01(){
        AuthService auth = new AuthService();
        auth.register("alice", "password123");

        boolean result = authlogin("alice", "password123");

        assertTrue(result);
    }

    void testValidLogin_TC02() {
        AuthSurvice auth = new AuthService();
        auth.register("alice", "password123");

        boolean result = auth.login("alice", "wrongpassword");

        assertFalse(result);
    }

}
