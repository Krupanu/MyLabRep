package project_1;

public class Enemy extends Character {

    public Enemy(String name, int x, int y, int health) {
        super(name, x, y, health);
    }

    @Override
    public void move(int dx, int dy) {
        x += dx;
        y += dy;
        System.out.println(name + " крадётся к (" + x + ", " + y + ")");
    }

    @Override
    public void render() {
        System.out.println("Отрисовка врага: " + name);
    }

    @Override
    public void attack() {
        System.out.println(name + " кусает героя!");
    }
}
