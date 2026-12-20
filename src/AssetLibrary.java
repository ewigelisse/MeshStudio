import java.util.ArrayList;

public class AssetLibrary { // REQUIREMENT 1 – Manages a group of Asset objects (aggregation)
    private final ArrayList<Asset> assets = new ArrayList<>(); // REQUIREMENT 5 – Collections: ArrayList<Asset>

    public void addAsset(Asset asset) {
        if (asset != null) {
            this.assets.add(asset);
        } else {
            System.out.println("Error: Asset cannot be null.");
        }
    }

    public void displayAllAssets() {
        if (assets.isEmpty()) {
            System.out.println("No assets found.");
        } else {
            for (Asset asset : assets) {
                asset.displayInfo(); // Runtime polymorphism: the subclass version of displayInfo() is called
            }
        }
    }

    public int getAssetCount() {
        return assets.size();
    }

    // REQUIREMENT 3 – Overloading: searchAsset with different parameters
    public Asset searchAsset(String name) {
        return searchAsset(name, true);
    }

    public Asset searchAsset(String name, boolean ignoreCase) {
        if (name == null || name.isBlank()) {
            System.out.println("Error: Name cannot be null or blank.");
            return null;
        }
        for (Asset asset : assets) {
            if (ignoreCase) {
                if (asset.getName().equalsIgnoreCase(name)) {
                    return asset;
                }
            } else {
                if (asset.getName().equals(name)) {
                    return asset;
                }
            }
        }
        return null;
    }

    public boolean removeAsset(String name) {
        Asset foundAsset = searchAsset(name, true);
        if (foundAsset != null) {
            assets.remove(foundAsset);
            return true;
        } else {
            return false;
        }
    }
}