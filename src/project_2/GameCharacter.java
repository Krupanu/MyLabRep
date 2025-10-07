package project_2;

public class GameCharacter extends VisualObject implements IEffectApplicable {
    private int health;

    public GameCharacter(String name, int health) {
        super(name);
        this.health = health;
    }

    @Override
    public void render() {
        System.out.println("Отрисовка персонажа: " + name + " (HP: " + health + ")");
    }

    @Override
    public void update() {
        System.out.println(name + " перемещается по карте.");
    }

    @Override
    public void applyEffect(String effectName) {
        System.out.println(name + " получает эффект: " + effectName);
        if (effectName.equalsIgnoreCase("heal")) {
            health += 10;
            System.out.println(name + " восстановил здоровье. HP = " + health);
        }
    }
}
