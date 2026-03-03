package main.java.game;

public class Player {
    public String username;
    public Party party;

    public Player(String username){
        this.username = username;
        this.party = new Party();
    }

    public void addParty(Party p){ this.party = p; }
}
