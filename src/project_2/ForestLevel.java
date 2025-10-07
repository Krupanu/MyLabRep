package project_2;

public class ForestLevel extends Level {

    public ForestLevel(String levelName, int difficulty) {
        super(levelName, difficulty);
    }

    @Override
    public void loadAssets() {
        System.out.println("Загрузка ассетов лесного уровня...");
    }

    public void playMusic() {
        System.out.println("Воспроизводится фоновая музыка леса.");
    }
}

