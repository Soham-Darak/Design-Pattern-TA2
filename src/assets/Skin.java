package assets;

import prototype.GameAsset;

public class Skin extends GameAsset {

    private String color;

    public Skin(String id, String name, String color) {
        super(id, name);
        this.color = color;
    }

    @Override
    public GameAsset cloneAsset() {
        return new Skin(id, name, color);
    }

    @Override
    public void showDetails() {
        System.out.println("Skin: " + name + " | Color: " + color);
    }
}