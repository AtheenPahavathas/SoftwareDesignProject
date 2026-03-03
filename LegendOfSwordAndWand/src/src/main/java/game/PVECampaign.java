package main.java.game;

import java.util.Map;

public class PVECampaign {
    public int currentRoom = 1;

    public void nextRoom() { currentRoom++; }

    public Map<String,Object> saveState() { return Map.of("room", currentRoom); }

    public void loadState(Map<String,Object> state){
        currentRoom = (int) state.get("room");
    }
    
}
