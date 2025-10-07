package project_2;

public abstract class VisualObject implements IRenderable {
    protected String name;

    public VisualObject(String name) {
        this.name = name;
    }

    public abstract void update();
}
