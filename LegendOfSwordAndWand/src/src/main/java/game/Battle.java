package main.java.game;

public class Battle {
    
    public static class Hero {
        public int HP, ATK, Mana;
        public Hero(int HP, int ATK, int Mana){ this.HP=HP; this.ATK=ATK; this.Mana=Mana;}
    }

    public static class Enemy {
        public int HP, DEF;
        public boolean stunned = false;
        public Enemy(int HP, int DEF) { this.HP=HP; this.DEF=DEF; }
    }

    public void basicAttack(Hero hero, Enemy enemy) {
        int dmg = Math.max(1, hero.ATK - enemy.DEF);
        enemy.HP -= dmg;
        if(enemy.HP < 0) enemy.HP = 0;
    }

    public void berserkerAttack(Hero hero, Enemy enemy){
        if(hero.Mana<20) return;
        hero.Mana -= 20;
        int dmg = Math.max(1, 2*hero.ATK - enemy.DEF);
        enemy.HP -= dmg;
        enemy.stunned = true;
    }
}

