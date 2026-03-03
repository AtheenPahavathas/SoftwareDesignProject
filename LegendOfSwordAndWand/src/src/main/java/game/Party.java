package main.java.game;
import java.util.ArrayList;
import java.util.List;

public class Party {
    public List<Hero> heroes = new ArrayList<>();

    public boolean addHero(Hero hero){
        if(heroes.size() >= 5) return false;
        heroes.add(hero);
        return true;
    }

}
