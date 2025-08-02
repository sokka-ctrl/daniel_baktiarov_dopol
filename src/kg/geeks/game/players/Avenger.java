package kg.geeks.game.players;

import kg.geeks.game.general.RPG_Game;

public class Avenger extends Hero{
    public Avenger(int health, int damage, String name) {
       super(health, damage, name, SuperAbility.SAFE_GROUP);
    }


    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        int chance = RPG_Game.random.nextInt(0, 100);
        if (chance <= 20){
            for(Hero hero : heroes){
                if (hero.getHealth() > 0){
                    hero.setHealth(hero.getHealth() + boss.getDamage());
                }
            }
            System.out.println("Avenger safe group");
        }
    }
}
