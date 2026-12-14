import java.util.ArrayList;
public class AssetLibrary {
    private final ArrayList<Asset> assets = new ArrayList<>();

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
                asset.displayInfo();
            }
        }
    }

    public int getAssetCount() {
        return assets.size();
    }

    public Asset searchAsset(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Error: Name cannot be null or blank.");
            return null;
        }
        for (Asset asset : assets) {
            if (asset.getName().equalsIgnoreCase(name)) {
                return asset;
            }
        }
        return null;
    }

    public boolean removeAsset(String name) {
        Asset foundAsset = searchAsset(name);
        if (foundAsset != null) {
            assets.remove(foundAsset);
            return true;
        } else {
            return false;
        }
    }
}