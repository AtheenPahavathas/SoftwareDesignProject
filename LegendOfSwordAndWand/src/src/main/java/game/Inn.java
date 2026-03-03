package main.java.game;
import java.util.HashMap;
import java.util.Map;

public class Inn {
    public int playerGold = 100;
    public Map<String,Integer> inventory = new HashMap<>();

    public boolean buyItem(String item, int cost){
        if(playerGold < cost) return false;
        playerGold -= cost;
        inventory.put(item, inventory.getOrDefault(item,0)+1);
        return true;
    }
}
