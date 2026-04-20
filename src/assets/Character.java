package assets;

import prototype.GameAsset;

public class Character extends GameAsset {

    private int health;
    private String role;

    public Character(String id, String name, int health, String role) {
        super(id, name);
        this.health = health;
        this.role = role;
    }

    @Override
    public GameAsset cloneAsset() {
        return new Character(id, name, health, role);
    }

    @Override
    public void showDetails() {
        System.out.println("Character: " + name + " | Role: " + role + " | HP: " + health);
    }

    public void setRole(String role) {
        this.role = role;
    }
}