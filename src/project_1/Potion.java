package project_1;

public class Potion extends GameObject implements IUsable {
    private int healAmount;

    public Potion(String name, int x, int y, int healAmount) {
        super(name, x, y);
        this.healAmount = healAmount;
    }

    @Override
    public void render() {
        System.out.println("Отрисовка предмета: " + name);
    }

    @Override
    public void use() {
        System.out.println(name + " использован. Восстанавливает " + healAmount + " HP.");
    }
}
