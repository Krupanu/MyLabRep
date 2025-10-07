package project_1;

public abstract class Character extends GameObject implements IAttackable {
    protected int health;

    public Character(String name, int x, int y, int health) {
        super(name, x, y);
        this.health = health;
    }

    public abstract void move(int dx, int dy);

    public void heal(int amount) {
        health += amount;
        System.out.println(name + " восстановил " + amount + " здоровья. Текущее HP: " + health);
    }
}
