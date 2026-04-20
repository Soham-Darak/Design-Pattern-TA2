package app;

import assets.Character;
import manager.*;
import prototype.GameAsset;
import assets.*;

public class Main {

    public static void main(String[] args) {

        GameManager gm = new GameManager();
        InventoryManager inventory = new InventoryManager();

        // Load assets
        utils.AssetLoader.loadAssets();

        // Clone Character
        GameAsset char1 = gm.createAsset("char_knight");
        ((Character) char1).setRole("Warrior");

        // Clone Weapon
        GameAsset weapon1 = gm.createAsset("weapon_sword");
        ((Weapon) weapon1).setDamage(70);

        // Clone Skin
        GameAsset skin1 = gm.createAsset("skin_red");

        // Add to inventory
        inventory.addAsset(char1);
        inventory.addAsset(weapon1);
        inventory.addAsset(skin1);

        // Show Inventory
        inventory.showInventory();
    }
}