package manager;

import prototype.GameAsset;
import registry.AssetRegistry;

public class GameManager {

    public GameAsset createAsset(String type) {
        return AssetRegistry.getAsset(type);
    }
}