package project_2;

public class MyClass {
    public static void main(String[] args) {


        Level forest = new ForestLevel("Adventure forest", 2);
        forest.loadAssets();
        forest.start();

        GameCharacter hero = new GameCharacter("Knight", 100);
        Tree oak = new Tree("Oak");

        IRenderable[] renderables = { hero, oak };
        for (IRenderable r : renderables) {
            r.render();
        }

        IEffectApplicable effectTarget = hero;
        effectTarget.applyEffect("heal");

        VisualObject vo = new GameCharacter("Archer", 80);
        if (vo instanceof GameCharacter) {
            GameCharacter c = (GameCharacter) vo;
            c.applyEffect("poison");
        }

        hero.update();
        oak.update();

        ((ForestLevel) forest).playMusic();
    }
}
