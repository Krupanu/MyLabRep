package project_1;

public abstract class GameObject implements IEntity {
    protected String name;
    protected int x, y;

    public GameObject(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public abstract void render();

    @Override
    public void update() {
        System.out.println(name + " обновлён на позиции (" + x + ", " + y + ")");
    }
}

