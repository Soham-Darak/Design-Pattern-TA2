package assets;

import prototype.GameAsset;

public class Weapon extends GameAsset {

    private int damage;
    private String type;

    public Weapon(String id, String name, int damage, String type) {
        super(id, name);
        this.damage = damage;
        this.type = type;
    }

    @Override
    public GameAsset cloneAsset() {
        return new Weapon(id, name, damage, type);
    }

    @Override
    public void showDetails() {
        System.out.println("Weapon: " + name + " | Type: " + type + " | Damage: " + damage);
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }
}