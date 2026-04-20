package manager;

import prototype.GameAsset;
import java.util.ArrayList;
import java.util.List;

public class InventoryManager {

    private List<GameAsset> inventory = new ArrayList<>();

    public void addAsset(GameAsset asset) {
        inventory.add(asset);
        System.out.println("Added to inventory.");
    }

    public void showInventory() {
        System.out.println("\n--- Inventory ---");
        for (GameAsset asset : inventory) {
            asset.showDetails();
        }
    }
}