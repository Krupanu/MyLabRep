package project_1;

public class Hero extends Character {

    public Hero(String name, int x, int y, int health) {
        super(name, x, y, health);
    }

    @Override
    public void move(int dx, int dy) {
        x += dx;
        y += dy;
        System.out.println(name + " переместился в (" + x + ", " + y + ")");
    }

    @Override
    public void render() {
        System.out.println("Отрисовка героя: " + name);
    }

    @Override
    public void attack() {
        System.out.println(name + " атакует мечом!");
    }
}

