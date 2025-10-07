package project_2;

public class Tree extends VisualObject {
    public Tree(String name) {
        super(name);
    }

    @Override
    public void render() {
        System.out.println("Отрисовка дерева: " + name);
    }

    @Override
    public void update() {
        System.out.println(name + " слегка колышется от ветра.");
    }
}
