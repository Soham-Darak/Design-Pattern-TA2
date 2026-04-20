package registry;

import assets.Character;
import prototype.GameAsset;
import assets.*;

import java.util.HashMap;
import java.util.Map;

public class AssetRegistry {

    private static Map<String, GameAsset> assets = new HashMap<>();

    static {
        assets.put("char_knight", new Character("1", "Knight", 100, "Tank"));
        assets.put("weapon_sword", new Weapon("2", "Sword", 50, "Melee"));
        assets.put("skin_red", new Skin("3", "Red Fury", "Red"));
    }

    public static GameAsset getAsset(String key) {
        GameAsset asset = assets.get(key);
        return asset.cloneAsset();
    }
}