package project_2;

public abstract class Level implements IStartable {
    protected String levelName;
    protected int difficulty;

    public Level(String levelName, int difficulty) {
        this.levelName = levelName;
        this.difficulty = difficulty;
    }

    public abstract void loadAssets();

    @Override
    public void start() {
        System.out.println("Запуск уровня: " + levelName + " (Сложность: " + difficulty + ")");
    }
}

