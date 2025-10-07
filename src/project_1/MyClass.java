package project_1;

public class MyClass {
    public static void main(String[] args) {

        Hero hero = new Hero("Player", 0, 0, 100);
        Enemy goblin = new Enemy("Enemy", 5, 5, 50);
        Potion potion = new Potion("Healing potion", 3, 3, 25);

        IEntity[] entities = { hero, goblin, potion };
        for (IEntity e : entities) {
            e.update();
        }

        IAttackable attacker = hero;
        attacker.attack();

        IUsable usable = potion;
        usable.use();

        GameObject obj = new Enemy("Enemy_2", 7, 8, 70);
        if (obj instanceof Enemy) {
            Enemy e = (Enemy) obj;
            e.attack();
        }

        hero.move(2, 3);
        goblin.move(-1, 0);

        hero.heal(20);
        potion.render();
    }
}
