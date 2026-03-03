package main.java.auth;

import java.util.HashMap;
import java.util.Map;

public class AuthService {
    private Map<String, String> users = new HashMap<>();

    public boolean register(String username, String password) {
        if(users.containsKey(username)) return false;
        users.put(username, password);
        return true;
    }

    public boolean login(String username, String password) {
        return password.equals(users.get(username));
    }

    public Object getUser(String username) {
        return users.containsKey(username) ? username : null;
    }
}
