// REQUIREMENT 1, 4 – Abstract class: template for all asset types (abstract + concrete methods)
public abstract class Asset {
    private String name = "Unknown";
    private static int totalAssets = 0; // REQUIREMENT 6 – Static variable: counts all created assets

    public Asset(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public static int getTotalAssets() { // REQUIREMENT 6 – Static method
        return totalAssets;
    }

    // Static method: called by subclasses only after all validation succeeds
    protected static void increaseTotalAssets() {
        totalAssets++;
    }

    public final void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Asset name cannot be null or blank.");
        }
    }

    // REQUIREMENT 4 – Abstract method, implemented by each subclass
    public abstract void displayInfo();
}
