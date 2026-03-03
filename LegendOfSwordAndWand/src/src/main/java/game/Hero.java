package main.java.game;

public class Hero {
    public String name;
    public int level;
    public int XP;
    public int HP = 10;

    public Hero(String name, int level, int XP) {
        this.name = name; this.level = level; this.XP = XP;
    }

    public void gainXP(int xp){ this.XP += xp; }

    public void levelUpIfEligible(){
        if(this.XP >= 500){
            this.level++;
            this.HP += 10;
            this.XP -= 500;
        }
    }
}


