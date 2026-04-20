package prototype;

public abstract class GameAsset implements Cloneable {

    protected String id;
    protected String name;

    public GameAsset(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract GameAsset cloneAsset();

    public abstract void showDetails();
}